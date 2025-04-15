package it.polimi.galaxytrucker.Model.Utils.Exceptions;

public class InvalidJSONPenaltyEffectException extends JSONParsingException {
    public InvalidJSONPenaltyEffectException() {
        super("Invalid penaltyEffect in JSON");
    }
}
