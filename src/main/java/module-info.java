module it.polimi.galaxytrucker {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.json;
    requires java.smartcardio;
    requires java.sql;

    // FXML needs reflection access
    opens it.polimi.galaxytrucker to javafx.fxml;
    opens it.polimi.galaxytrucker.Model.Tiles to javafx.fxml;
    opens it.polimi.galaxytrucker.Model.Tiles.Utils to javafx.fxml;
    opens it.polimi.galaxytrucker.Model.Game to javafx.fxml;
    opens it.polimi.galaxytrucker.GUI.menu to javafx.fxml;
    opens it.polimi.galaxytrucker.GUI.gameBoard to javafx.fxml;
    opens it.polimi.galaxytrucker.GUI.midGame to javafx.fxml;
    opens it.polimi.galaxytrucker.GUI.finalScores to javafx.fxml;

    // Public API exports
    exports it.polimi.galaxytrucker;
    exports it.polimi.galaxytrucker.Controller;
    exports it.polimi.galaxytrucker.Controller.CardControllers;
    exports it.polimi.galaxytrucker.GUI.finalScores;
    exports it.polimi.galaxytrucker.GUI.gameBoard;
    exports it.polimi.galaxytrucker.GUI.menu;
    exports it.polimi.galaxytrucker.GUI.midGame;
    exports it.polimi.galaxytrucker.Model.Cards;
    exports it.polimi.galaxytrucker.Model.Cards.Utils;
    exports it.polimi.galaxytrucker.Model.Enums;
    exports it.polimi.galaxytrucker.Model.Game;
    exports it.polimi.galaxytrucker.Model.Game.Exceptions;
    exports it.polimi.galaxytrucker.Model.Tiles;
    exports it.polimi.galaxytrucker.Model.Tiles.Exceptions;
    exports it.polimi.galaxytrucker.Model.Tiles.Utils;
    exports it.polimi.galaxytrucker.Model.Utils.CardParsers;
    exports it.polimi.galaxytrucker.Model.Utils.Exceptions;
    exports it.polimi.galaxytrucker.Model.Utils.TileParsers;
    exports it.polimi.galaxytrucker.Network.Client;
    exports it.polimi.galaxytrucker.Network.Messages;
    exports it.polimi.galaxytrucker.Network.Messages.ConnectionMessages;
    exports it.polimi.galaxytrucker.Network.Messages.FixErrorsMessages;
    exports it.polimi.galaxytrucker.Network.Messages.MidGameMessages;
    exports it.polimi.galaxytrucker.Network.Messages.ShipBuildingMessages;
    exports it.polimi.galaxytrucker.Network.Requests.ConnectionRequests;
    exports it.polimi.galaxytrucker.Network.Requests.GameRequests;
    exports it.polimi.galaxytrucker.Network.Requests.GameRequests.EndGameRequests;
    exports it.polimi.galaxytrucker.Network.Requests.GameRequests.FixErrorsRequests;
    exports it.polimi.galaxytrucker.Network.Requests.GameRequests.MidGameRequests;
    exports it.polimi.galaxytrucker.Network.Requests.GameRequests.ShipBuildingRequests;
    exports it.polimi.galaxytrucker.Network.Requests.Utils;
    exports it.polimi.galaxytrucker.Network.Responses.ConnectionResponses;
    exports it.polimi.galaxytrucker.Network.Responses.GameResponses.EndGameResponses;
    exports it.polimi.galaxytrucker.Network.Responses.GameResponses.FixErrorsResponses;
    exports it.polimi.galaxytrucker.Network.Responses.GameResponses.MidGameResponses;
    exports it.polimi.galaxytrucker.Network.Responses.GameResponses.ShipBuildingResponses;
    exports it.polimi.galaxytrucker.Network.Responses.Utils;
    exports it.polimi.galaxytrucker.Network.Server;
    exports it.polimi.galaxytrucker.Network.Utils;
    exports it.polimi.galaxytrucker.Utils;
}