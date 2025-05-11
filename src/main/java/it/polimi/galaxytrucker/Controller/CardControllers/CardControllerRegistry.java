package it.polimi.galaxytrucker.Controller.CardControllers;

import it.polimi.galaxytrucker.Controller.Controller;
import it.polimi.galaxytrucker.Network.Server.Server;

/**
 * Singleton class that acts as a registry for managing the current card controller used in the application.
 * It extends the Controller class to integrate server-related operations.
 */
public class CardControllerRegistry extends Controller {
    private static CardControllerRegistry instance;
    private CardController currentCardController;

    private CardControllerRegistry(Server server) {
        super(server);
    }

    public static CardControllerRegistry getInstance(Server server){
        if(instance == null) instance = new CardControllerRegistry(server);
        return instance;
    }

    public static CardControllerRegistry getInstance(){
        return instance;
    }

    public CardController getCurrentCardController() {
        return currentCardController;
    }

    public void setCurrentCardController(CardController currentCardController) {
        this.currentCardController = currentCardController;
    }
}
