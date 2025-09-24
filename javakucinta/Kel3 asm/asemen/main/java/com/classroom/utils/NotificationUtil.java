package com.classroom.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class NotificationUtil {

    public static void showReservationNotification(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Reservation Notification");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void showCancellationNotification(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Cancellation Notification");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void showErrorNotification(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error Notification");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}