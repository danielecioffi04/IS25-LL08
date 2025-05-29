# Network layer

The main classes of the network layer are:
- Server
- ClientHandler
- Client
- NetworkIO
- Request
- Response
- Message

Server and client communicate via requests and responses but the client can also receive asynchronous messages from the server. More specifically server spawns a
ClientHandler for each client. The ClientHandler satisfies his client request and sends him messages when it needs to.

To have a better understanding of the network workflow here is a sequence diagram:

![alt text](networkDiagram.png)


# Server
The server class is responsible for accepting incoming requests, spawning ClientHandlers and
sending messages to specific users.

### Connection acceptance
Once a new server object is created the constructor starts a thread for connection acceptance:

```java
public Server(int port) throws IOException {
    this.serverSocket = new ServerSocket(port);
    this.clientHandlers = new ArrayList<>();
    Thread acceptConnectionThread = new Thread(() -> {
        try {
            acceptConnections();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    });
    acceptConnectionThread.start();
}
```

acceptConnection() creates the socket for the incoming connections, creates the ClientHandler and updates the clienHandlers arrayList.
```java
private void acceptConnections() throws IOException {
        ConnectionController.getInstance(this);

        while(true){
            Socket socket = serverSocket.accept();
            ClientHandler clientHandler = new ClientHandler(this, currentId++, socket);
            clientHandlers.add(clientHandler);
        }
}
```

### Message forwarding
Server can also broadcast messages:
```java
public void broadcastMessage(Message message) throws IOException {
        for(ClientHandler c : clientHandlers){
            boolean response = c.sendMessage(message);
            if(!response){
                for(int i=0 ; i<5 && !response; i++){
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.err.println("Client "+ c.getID() +" didn't receive the message, sending again...");
                    response = c.sendMessage(message);
                }
                if(!response){
                    System.err.println("Server Crashed");
                    for(ClientHandler c1 : clientHandlers){
                        c1.getSocketWrapper().getSocket().close();
                    }
                }
            }
        }
}
```

or send a message to a specific user:
```java
public static void sendMessageToUser(String username, Message message) throws IOException {
        for(ClientHandler c : clientHandlers){
            if(c.getUsername().equals(username)){
                boolean response = c.sendMessage(message);
                if(!response){
                    for(int i=0 ; i<5 && !response; i++){
                        try {
                            Thread.sleep(200);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.err.println("Client "+ c.getID() +" didn't receive the message, sending again...");
                        response = c.sendMessage(message);
                    }
                    if(!response){
                        System.err.println("Server Crashed");
                        for(ClientHandler c1 : clientHandlers){
                            c1.getSocketWrapper().getSocket().close();
                        }
                    }
                }
            }
        }
}
```

### Server as clients infos endpoint
Since the server has all the information of the clients connected to it (such as username and chosen color),
it can be used as an endpoint to request specific client information:
```java
public static HashMap<String, Color> getPlayerInfos(){
        HashMap<String, Color> result = new HashMap<>();

        for(ClientHandler c : clientHandlers){
            if(c.getUsername() != null) result.put(c.getUsername(), c.getColor());
        }

        return result;
}
```

# ClientHandler
Messages are handled with futures (a sort of promise). When the clientHandler sends a message it creates a future.
This future has a timeout and has to be satisfied by the end of it.

### Request/Message waiting
ClientHandler waits for a request or a messageAck on the respective socket and handles them respectively.

```java
private void startListenerThread() {
        Thread listener = new Thread(() -> {
            try {
                while (true) {
                    Object obj = receiveObject(this.socketWrapper);

                    if (obj instanceof Request) {
                        handleRequest((Request) obj);
                    } else if (obj instanceof MessageAcknowledgement ack) {
                        UUID ackId = ack.getMessageID();
                        CompletableFuture<Boolean> future = pendingAcks.get(ackId);
                        if (future != null) {
                            future.complete(true);
                        } else {
                            System.err.println("ACK ricevuto ma nessun future trovato per: " + ackId);
                        }
                    } else {
                        System.err.println("Unknown message received: " + obj);
                    }
                }
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Client "+getID()+" disconnected, removing player from match");
                if(Model.instance() != null){
                    Model.instance().removePlayer(username);
                    Server.removeHandler(this);
                }
            }
        });

        listener.setDaemon(true);
        listener.start();
}
```

### Message sending
```java
public boolean sendMessage(Message message) throws IOException {
        UUID id = message.getMessageId();
        CompletableFuture<Boolean> ackFuture = new CompletableFuture<>();

        pendingAcks.put(id, ackFuture);

        // Timeout di 2 secondi
        ackFuture.orTimeout(2, TimeUnit.SECONDS);

        sendMessage(this.socketWrapper, message);

        try {
            ackFuture.join(); // aspetta l'ACK
            return true;
        } catch (CompletionException e) {
            System.err.println("Timeout for message: " + id);
            return false;
        } finally {
            pendingAcks.remove(id);
        }
}
```

### Request handling
```java
private void handleRequest(Request request) throws IOException {
        String requestID = request.getRequestID();

        // Controlla se la richiesta è già stata elaborata
        if (processedRequestsCache.containsKey(requestID)) {
            System.out.println("Duplicate request received, sending cached response for ID: " + requestID);
            sendResponse(this.socketWrapper, processedRequestsCache.get(requestID));
            return;
        }

        Response response = request.handle(this);
        processedRequestsCache.put(requestID, response); // Memorizza la risposta nella cache
        sendResponse(this.socketWrapper, response);
}
```

# Client
### Response/Message waiting
```java
private void startListenerThread() {
        Thread listener = new Thread(() -> {
            try {
                while (true) {
                    /**
                     * Received object can be Response or Message and has to be handled differently
                     */
                    Object obj = receiveObject(this.socketWrapper);

                    if (obj instanceof Response) {
                        handleResponse((Response) obj);
                    } else if (obj instanceof Message) {
                        handleMessage((Message) obj);
                    } else {
                        System.err.println("Unknown message received: " + obj);
                    }
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e){
                try {
                    System.out.println("closing socket...");
                    socketWrapper.getSocket().close();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                sendDisconnectionMessage();
            }
        });

        listener.setDaemon(true);
        listener.start();
}
```

### Request sending
```java
public Response sendRequest(Request request) throws IOException {
        final int MAX_RETRIES = 5;
        final long TIMEOUT_MS = 1000;

        String requestId = request.getRequestID();
        CompletableFuture<Response> future = pendingRequests.computeIfAbsent(
                request.getRequestID(), k -> new CompletableFuture<>()
        );

        for (int i = 0; i < MAX_RETRIES; i++) {
            try {
                sendRequest(this.socketWrapper, request);
                
                return future.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e) {
                System.err.println("Timeout waiting for response ID: " + requestId + ". Retrying...");
                if (future.isDone()) {
                    return future.join();
                }
            } catch (ExecutionException e) {
                System.err.println("Execution error on response ID: " + requestId + ": " + e.getCause());
                break;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.err.println("Timeout retries exhausted. Waiting indefinitely for last chance for ID: " + requestId);
        try {
            return future.get(); // aspetta indefinitamente dopo i retry
        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Final wait failed for ID: " + requestId);
            return null;
        }
}
```

### Response handling
```java
private void handleResponse(Response response) {
        CompletableFuture<Response> future = pendingRequests.get(response.getRequestID());
        if (future != null) {
            if (future.complete(response)) {
                pendingRequests.remove(response.getRequestID());
            } else {
                System.err.println("Response for ID: " + response.getRequestID() + " received but future already completed.");
            }
        } else {
            System.err.println("Unwanted response: " + response + " for ID: " + response.getRequestID() + ". No pending request found.");
        }
}
```

### Message handling
Once a message is received it gets forwarded to all the messageListeners (GUI Controllers).

```java
private void handleMessage(Message message) throws IOException {
        sendMessageAck(this.socketWrapper, new MessageAcknowledgement(message.getMessageId()));
        for (MessageListener listener : listeners) {
            listener.onMessageReceived(message);
        }
}
```