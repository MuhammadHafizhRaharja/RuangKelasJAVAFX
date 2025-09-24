module com.apis {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.apis to javafx.fxml;
    exports com.apis;
}
