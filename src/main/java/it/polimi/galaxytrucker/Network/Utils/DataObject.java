package it.polimi.galaxytrucker.Network.Utils;

import java.io.Serializable;

public class DataObject implements Serializable {
    private String header;
    private Object body;

    public DataObject(String header, Object body){
        this.header = header;
        this.body = body;
    }

    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public Object getBody() {
        return body;
    }

    public void setBody(Object body) {
        this.body = body;
    }
}
