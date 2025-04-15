package it.polimi.galaxytrucker.Model.Utils.Exceptions;

public class InvalidJSONDirectionException extends JSONParsingException {
    public InvalidJSONDirectionException() {
        super("Invalid direction in JSON");
    }
}
