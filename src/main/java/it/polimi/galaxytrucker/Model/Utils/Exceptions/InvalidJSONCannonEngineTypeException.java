package it.polimi.galaxytrucker.Model.Utils.Exceptions;

public class InvalidJSONCannonEngineTypeException extends RuntimeException {
    public InvalidJSONCannonEngineTypeException() {
        super("Invalid CannonEngine type in JSON");
    }
}
