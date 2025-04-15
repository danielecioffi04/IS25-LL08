package it.polimi.galaxytrucker.Model.Utils.Exceptions;

public abstract class JSONParsingException extends RuntimeException {
    public JSONParsingException(String message) {
        super(message);
    }
}
