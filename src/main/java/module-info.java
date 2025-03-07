module it.polimi.galaxytrucker {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens it.polimi.galaxytrucker to javafx.fxml;
    exports it.polimi.galaxytrucker;
}