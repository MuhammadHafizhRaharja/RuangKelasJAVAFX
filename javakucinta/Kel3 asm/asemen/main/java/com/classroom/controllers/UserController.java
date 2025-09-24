package com.classroom.controllers;

import com.classroom.models.User;
import com.classroom.models.Lecturer;
import com.classroom.models.Student;
import com.classroom.utils.ErrorHandler;
import com.classroom.utils.NotificationUtil;

public class UserController {

    public User login(String email, String password) {
        // Logic for user authentication
        // Return the authenticated user (Lecturer or Student)
    }

    public void registerUser(String name, String email, String password, String role) {
        // Logic for user registration
        // Create a new User (Lecturer or Student) based on the role
    }

    public void cancelReservation(User user, int reservationId) {
        // Logic for canceling a reservation made by the user
        // Notify the user about the cancellation
    }

    public void notifyUser(User user, String message) {
        NotificationUtil.sendNotification(user, message);
    }

    public void handleError(Exception e) {
        ErrorHandler.logError(e);
    }
}