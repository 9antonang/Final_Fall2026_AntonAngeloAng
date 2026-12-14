module Final_Fall2026_AntonAngeloAng {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens application to javafx.graphics, javafx.fxml;
    opens model to javafx.base;

    exports application;
    exports database;
    exports model;
    exports Thread;
}