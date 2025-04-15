package it.polimi.galaxytrucker.Model.Utils.Exceptions;

public class InvalidJSONCarhoHoldTypeException extends JSONParsingException {
    public InvalidJSONCarhoHoldTypeException() {
        super("Invalid JSON type for CargoHold");
    }
}
