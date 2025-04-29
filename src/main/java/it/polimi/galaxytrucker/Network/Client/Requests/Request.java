package it.polimi.galaxytrucker.Network.Client.Requests;

public abstract class Request {
    public String header;

    public Request(String header) {
        this.header = header;
    }

    public String getHeader() {
        return header;
    }
}
