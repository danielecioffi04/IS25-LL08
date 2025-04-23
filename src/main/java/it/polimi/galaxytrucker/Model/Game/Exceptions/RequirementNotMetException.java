package it.polimi.galaxytrucker.Model.Game.Exceptions;

public class RequirementNotMetException extends RuntimeException {
  public RequirementNotMetException(String message) {
    super(message);
  }
}
