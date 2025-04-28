package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class InvalidUsernameException extends RuntimeException {
    public InvalidUsernameException() {
        super("Invalid username - username not found");
    }
}
