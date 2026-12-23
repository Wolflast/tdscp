module umu.tds {
    requires javafx.controls;
    requires javafx.fxml;

    opens umu.tds.apps to javafx.fxml;
    opens umu.tds.vista to javafx.fxml;
    exports umu.tds.apps;
}
