package it.polimi.galaxytrucker.Network.Utils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Map;

/**
 * RequestHandler interface implemented by Client and ClientHandler.
 */
public interface RequestHandler {
    Map<String, Runnable> getVoidMethodMap();
    SocketWrapper getSocketWrapper();

    /**
     * Reads a string from the InputStream which contains the name of the method that needs to be invoked on the client.
     * Then invokes the requestedMethod.
     * Requests are sent in this form "request:requestName".
     * The field requestName specifies the target method that need to be invoked by the peer that needs to satisfy the request
     * @param obj Object on which the request must be handled. It can be either a ClientHandler or a Client object
     */
    default void handleRequest(RequestHandler obj, String request){
        ObjectOutputStream out = obj.getSocketWrapper().getOut();
        String methodName = request.split(":")[1].split("\n")[0];
        if(obj.getVoidMethodMap().get(methodName) == null || methodName == null) {
            try {
                out.writeUTF("Invalid request");
                out.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        else obj.getVoidMethodMap().get(methodName).run();
    }

    /**
     * Catches a message received by the other end then handles it.
     * If the message contains "request:" then it's requesting a service
     * @param obj caller object
     */
    default void messageListener(RequestHandler obj){
        ObjectInputStream in = obj.getSocketWrapper().getIn();
        while(!obj.getSocketWrapper().getSocket().isClosed()){
            String message;
            try {
                message = in.readUTF();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if(message.contains("request:")) handleRequest(this, message);
            else handleResponse(message);
        }
    }

    void handleResponse(String response);
}
