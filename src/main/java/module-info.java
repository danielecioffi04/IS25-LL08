module it.polimi.galaxytrucker {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens it.polimi.galaxytrucker to javafx.fxml;
    exports it.polimi.galaxytrucker;
    exports it.polimi.galaxytrucker.client.gui.menu;
    opens it.polimi.galaxytrucker.client.gui.menu to javafx.fxml;
    exports it.polimi.galaxytrucker.client.gui.gameBoard;
    opens it.polimi.galaxytrucker.client.gui.gameBoard to javafx.fxml;
}