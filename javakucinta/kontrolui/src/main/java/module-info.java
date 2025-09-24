module com.javaepex {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.javaepex to javafx.fxml;
    exports com.javaepex;
}
