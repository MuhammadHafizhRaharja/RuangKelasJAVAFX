module com.hafizh {
    requires transitive javafx.controls;
    requires javafx.fxml;

    opens com.hafizh to javafx.fxml;
    exports com.hafizh;
}
