package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class RequirementNotMetException extends RuntimeException {
    public RequirementNotMetException() {
        super("Requirements are not met");
    }
}
