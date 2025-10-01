module com.example.urabank {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires kotlin.stdlib;
    requires java.xml;

    opens com.example.urabank.controller to javafx.fxml;
    opens com.example.urabank.model to com.google.gson;
    opens com.example.urabank to javafx.fxml;

    exports com.example.urabank;
    exports com.example.urabank.controller;
    exports com.example.urabank.model;

}
