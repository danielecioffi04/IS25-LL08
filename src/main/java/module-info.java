module it.polimi.galaxytrucker {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.json;
    requires java.smartcardio;
    requires java.sql;

    opens it.polimi.galaxytrucker to javafx.fxml;
    opens it.polimi.galaxytrucker.Model to javafx.fxml;
    exports it.polimi.galaxytrucker.Model.Tiles;
    exports it.polimi.galaxytrucker.Model.Tiles.Exceptions;
    exports it.polimi.galaxytrucker.Model.Cards;
    exports it.polimi.galaxytrucker.Model.Cards.Utils;
    exports it.polimi.galaxytrucker.Model.Enums;
    opens it.polimi.galaxytrucker.Model.Tiles to javafx.fxml;
    exports it.polimi.galaxytrucker.Model.Tiles.Utils;
    opens it.polimi.galaxytrucker.Model.Tiles.Utils to javafx.fxml;
    exports it.polimi.galaxytrucker.Model.Game;
    exports it.polimi.galaxytrucker.Model.Game.Exceptions;
    opens it.polimi.galaxytrucker.Model.Game to javafx.fxml;
    opens it.polimi.galaxytrucker.Network to javafx.fxml;
    exports it.polimi.galaxytrucker;
    exports it.polimi.galaxytrucker.client.gui.menu;
    opens it.polimi.galaxytrucker.client.gui.menu to javafx.fxml;
    exports it.polimi.galaxytrucker.client.gui.gameBoard;
    opens it.polimi.galaxytrucker.client.gui.gameBoard to javafx.fxml;
    exports it.polimi.galaxytrucker.Network.Client;
    exports it.polimi.galaxytrucker.Network.Server;
    exports it.polimi.galaxytrucker.Network.Utils;
}