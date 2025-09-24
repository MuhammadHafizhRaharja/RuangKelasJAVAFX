module com.classroom {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.classroom to javafx.fxml;
    exports com.classroom;
    exports com.classroom.models;
    exports com.classroom.controllers;
    exports com.classroom.utils;
}