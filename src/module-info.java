module HealthSystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports main;
    exports view;
    exports model;

    opens view to javafx.fxml;
    opens model to javafx.base;
}