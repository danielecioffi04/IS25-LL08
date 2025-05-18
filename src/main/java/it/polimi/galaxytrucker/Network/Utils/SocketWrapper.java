package it.polimi.galaxytrucker.Network.Utils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

/**
 * SocketWrapper, contains socket and I/O streams
 */
public class SocketWrapper {
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private Scanner stdIn;

    public SocketWrapper(Socket socket){
        this.socket = socket;
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
            stdIn = new Scanner(System.in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Socket getSocket() {
        return socket;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }

    public ObjectOutputStream getOut() {
        return out;
    }

    public void setOut(ObjectOutputStream out) {
        this.out = out;
    }

    public ObjectInputStream getIn() {
        return in;
    }

    public void setIn(ObjectInputStream in) {
        this.in = in;
    }

    public Scanner getStdIn() {
        return stdIn;
    }

    public void setStdIn(Scanner stdIn) {
        this.stdIn = stdIn;
    }
}
