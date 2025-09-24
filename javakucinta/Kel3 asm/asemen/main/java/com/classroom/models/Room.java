package com.classroom.models;

public class Room implements Reservable {
    private String roomNumber;
    private int capacity;
    private boolean isAvailable;

    public Room(String roomNumber, int capacity) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.isAvailable = true; // By default, the room is available
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void reserve() {
        if (isAvailable) {
            isAvailable = false;
        } else {
            throw new IllegalStateException("Room is already reserved.");
        }
    }

    public void cancelReservation() {
        isAvailable = true;
    }
}