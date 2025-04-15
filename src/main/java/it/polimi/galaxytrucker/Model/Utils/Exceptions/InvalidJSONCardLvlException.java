package it.polimi.galaxytrucker.Model.Utils.Exceptions;

public class InvalidJSONCardLvlException extends JSONParsingException {
    public InvalidJSONCardLvlException() {
        super("Invalid card level in JSON");
    }
}
