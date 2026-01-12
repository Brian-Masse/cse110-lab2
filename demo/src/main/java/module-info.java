module lab2 {
    requires javafx.controls;
    requires javafx.fxml;

    opens lab2 to javafx.fxml;
    exports lab2;
}
