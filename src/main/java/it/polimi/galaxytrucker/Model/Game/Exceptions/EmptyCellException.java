package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class EmptyCellException extends RuntimeException {
    public EmptyCellException() {
        super("Cell is empty");
    }
}
