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
        synchronized (socketWrapper){
            ObjectOutputStream out = socketWrapper.getOut();
            out.reset();
            out.writeObject(message);
            out.flush();
        }
    }

    default void sendMessageAck(SocketWrapper socketWrapper, MessageAcknowledgement messageAck) throws IOException {
        synchronized (socketWrapper){
            ObjectOutputStream out = socketWrapper.getOut();
            out.reset();
            out.writeObject(messageAck);
            out.flush();
        }
    }

    default Object receiveObject(SocketWrapper socketWrapper) throws IOException, ClassNotFoundException {
        ObjectInputStream in = socketWrapper.getIn();
        return in.readObject();
    }

    default void sendRequest(SocketWrapper socketWrapper, Request request) throws IOException {
        synchronized (socketWrapper){
            ObjectOutputStream out = socketWrapper.getOut();
            out.reset();
            out.writeObject(request);
            out.flush();
        }
    }

    default void sendResponse(SocketWrapper socketWrapper, Response response) throws IOException {
        synchronized (socketWrapper){
            ObjectOutputStream out = socketWrapper.getOut();
            out.reset();
            out.writeObject(response);
            out.flush();
        }
    }
}
