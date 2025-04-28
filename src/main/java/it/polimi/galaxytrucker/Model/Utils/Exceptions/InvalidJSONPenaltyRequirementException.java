package it.polimi.galaxytrucker.Model.Utils.Exceptions;

public class InvalidJSONPenaltyRequirementException extends JSONParsingException {
    public InvalidJSONPenaltyRequirementException() {
        super("Invalid penaltyRequirement in JSON");
    }
}
