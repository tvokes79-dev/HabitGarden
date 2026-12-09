module com.tristan.habitgarden {
    requires javafx.controls;
    requires javafx.fxml;
    exports com.tristan.habitgarden;
    opens com.tristan.habitgarden.controller to javafx.fxml;
}
