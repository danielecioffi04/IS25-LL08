package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class ReserveComponentsAlreadyFull extends RuntimeException {
    public ReserveComponentsAlreadyFull() {
        super("There are already 2 reserved components in the board");
    }
}
