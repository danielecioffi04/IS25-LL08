package it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests;

import it.polimi.galaxytrucker.Controller.FixErrorsController;
import it.polimi.galaxytrucker.Controller.ShipBuildingController;
import it.polimi.galaxytrucker.Network.Requests.Request;
import it.polimi.galaxytrucker.Network.Responses.Response;
import it.polimi.galaxytrucker.Network.Server.ClientHandler;

/**
 * Represents a request sent by a client to signal the end of the error-fixing phase
 * in the game. This request is handled by the server to verify if the client
 * has finished addressing errors on their game board.
 *
 * Upon handling, this request invokes the {@code endFixing} method in {@code FixErrorsController}
 * to process the client's completion of the error-fixing phase. The response generated
 * informs the client whether the operation was successfully completed.
 */
public class EndFixingRequest extends Request {
    public EndFixingRequest() {
        super();
    }

    @Override
    public Response handle(ClientHandler clientHandler) {
        FixErrorsController fixErrorsController = FixErrorsController.getInstance();
        return fixErrorsController.endFixing(clientHandler, this);
    }
}
