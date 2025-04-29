package it.polimi.galaxytrucker.Network.Utils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public interface MessageIO {
    default void sendDataObject(SocketWrapper socketWrapper, DataObject obj) throws IOException {
        ObjectOutputStream out = socketWrapper.getOut();
        out.writeObject(obj);
        out.flush();
    }

    default boolean receiveAck(SocketWrapper socketWrapper) throws IOException {
        ObjectInputStream in = socketWrapper.getIn();
        return in.readBoolean();
    }

    default String receiveString(SocketWrapper socketWrapper) throws IOException {
        ObjectInputStream in = socketWrapper.getIn();
        return in.readUTF();
    }

    default DataObject receiveDataObject(SocketWrapper socketWrapper) throws IOException, ClassNotFoundException {
        ObjectInputStream in = socketWrapper.getIn();
        return (DataObject) in.readObject();
    }

    default void sendBoolean(SocketWrapper socketWrapper, boolean bool) throws IOException {
        ObjectOutputStream out = socketWrapper.getOut();
        out.writeBoolean(bool);
        out.flush();
    }

    default void sendString(SocketWrapper socketWrapper, String string) throws IOException{
        ObjectOutputStream out = socketWrapper.getOut();
        out.writeUTF(string);
        out.flush();
    }
}
