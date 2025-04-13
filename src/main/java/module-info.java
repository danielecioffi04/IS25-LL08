module it.polimi.galaxytrucker {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.json;
    requires java.smartcardio;

    opens it.polimi.galaxytrucker to javafx.fxml;
    exports it.polimi.galaxytrucker.Model;
    opens it.polimi.galaxytrucker.Model to javafx.fxml;
    exports it.polimi.galaxytrucker.Model.Tiles;
    opens it.polimi.galaxytrucker.Model.Tiles to javafx.fxml;
    exports it.polimi.galaxytrucker.Model.Tiles.Utils;
    opens it.polimi.galaxytrucker.Model.Tiles.Utils to javafx.fxml;
    exports it.polimi.galaxytrucker.Network;
    opens it.polimi.galaxytrucker.Network to javafx.fxml;
}