package com.classroom.utils;

public class ErrorHandler {

    public static void handleError(Exception e) {
        // Log the error (this could be to a file, console, etc.)
        System.err.println("An error occurred: " + e.getMessage());
        e.printStackTrace();
        
        // Display a user-friendly message (this could be a dialog in the UI)
        // For example, you could use a dialog in JavaFX to show the error
        // Alert alert = new Alert(Alert.AlertType.ERROR);
        // alert.setTitle("Error");
        // alert.setHeaderText("An error occurred");
        // alert.setContentText(e.getMessage());
        // alert.showAndWait();
    }
}