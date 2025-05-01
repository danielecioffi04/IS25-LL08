package it.polimi.galaxytrucker.Network.Utils;

import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public interface NetworkIO {
    default boolean receiveBoolean(SocketWrapper socketWrapper) throws IOException {
        ObjectInputStream in = socketWrapper.getIn();
        return in.readBoolean();
    }

    default String receiveString(SocketWrapper socketWrapper) throws IOException {
        ObjectInputStream in = socketWrapper.getIn();
        return in.readUTF();
    }

    default void sendBoolean(SocketWrapper socketWrapper, boolean bool) throws IOException {
        ObjectOutputStream out = socketWrapper.getOut();
        out.writeBoolean(bool);
        out.flush();
    }

    default void sendPing(SocketWrapper socketWrapper) throws IOException {
        ObjectOutputStream out = socketWrapper.getOut();
        out.write(1);
        out.flush();
    }

    default void sendString(SocketWrapper socketWrapper, String string) throws IOException{
        ObjectOutputStream out = socketWrapper.getOut();
        out.writeUTF(string);
        out.flush();
    }

    default void sendRequest(SocketWrapper socketWrapper, Request request) throws IOException {
        ObjectOutputStream out = socketWrapper.getOut();
        out.writeObject(request);
        out.flush();
    }

    default Request receiveRequest(SocketWrapper socketWrapper) throws IOException, ClassNotFoundException {
        ObjectInputStream in = socketWrapper.getIn();
        if (in == null) {
            throw new IOException("Input stream is null, possibly due to client disconnection.");
        }
        try {
            return (Request) in.readObject();
        } catch (EOFException e) {
            System.err.println("Client closed the connection unexpectedly: " + e.getMessage());
            return null; // Return null to indicate that client disconnected
        }
    }

    default void sendResponse(SocketWrapper socketWrapper, Response response) throws IOException {
        ObjectOutputStream out = socketWrapper.getOut();
        out.writeObject(response);
        out.flush();
    }

    default Response receiveResponse(SocketWrapper socketWrapper) throws IOException, ClassNotFoundException {
        ObjectInputStream in = socketWrapper.getIn();
        return (Response) in.readObject();
    }
}
