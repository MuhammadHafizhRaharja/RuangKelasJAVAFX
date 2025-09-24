// filepath: /classroom-reservation-system/classroom-reservation-system/src/main/java/com/classroom/controllers/RoomController.java
package com.classroom.controllers;

import com.classroom.models.Room;
import com.classroom.utils.NotificationUtil;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class RoomController {

    @FXML
    private ListView<Room> roomListView;

    @FXML
    private TextField roomNumberField;

    @FXML
    private TextField capacityField;

    @FXML
    public void initialize() {
        loadRooms();
    }

    private void loadRooms() {
        // Load rooms from the data source and display them in the roomListView
        List<Room> rooms = Room.getAllRooms(); // Assuming a static method to get all rooms
        roomListView.getItems().addAll(rooms);
    }

    @FXML
    public void reserveRoom() {
        Room selectedRoom = roomListView.getSelectionModel().getSelectedItem();
        if (selectedRoom != null && selectedRoom.isAvailable()) {
            // Logic to reserve the room
            selectedRoom.reserve();
            NotificationUtil.sendNotification("Room " + selectedRoom.getRoomNumber() + " reserved successfully.");
            loadRooms(); // Refresh the room list
        } else {
            NotificationUtil.sendNotification("Room is not available for reservation.");
        }
    }

    @FXML
    public void cancelReservation() {
        Room selectedRoom = roomListView.getSelectionModel().getSelectedItem();
        if (selectedRoom != null && !selectedRoom.isAvailable()) {
            // Logic to cancel the reservation
            selectedRoom.cancelReservation();
            NotificationUtil.sendNotification("Reservation for room " + selectedRoom.getRoomNumber() + " canceled successfully.");
            loadRooms(); // Refresh the room list
        } else {
            NotificationUtil.sendNotification("No reservation found for the selected room.");
        }
    }
}