module EWASTESYSTEM {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens application to javafx.fxml, javafx.graphics;
}