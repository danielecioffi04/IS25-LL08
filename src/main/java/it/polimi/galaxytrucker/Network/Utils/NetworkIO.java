package it.polimi.galaxytrucker.Network.Utils;

import it.polimi.galaxytrucker.Network.Messages.Message;
import it.polimi.galaxytrucker.Network.Messages.MessageAcknowledgement;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Default methods used for sending objects across the network
 */
public interface NetworkIO {
    default void sendMessage(SocketWrapper socketWrapper, Message message) throws IOException {
        ObjectOutputStream out = socketWrapper.getOut();
        out.reset();
        out.writeObject(message);
        out.flush();
    }

    default void sendMessageAck(SocketWrapper socketWrapper, MessageAcknowledgement messageAck) throws IOException {
        ObjectOutputStream out = socketWrapper.getOut();
        out.reset();
        out.writeObject(messageAck);
        out.flush();
    }

    default Object receiveObject(SocketWrapper socketWrapper) throws IOException, ClassNotFoundException {
        ObjectInputStream in = socketWrapper.getIn();
        return in.readObject();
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
