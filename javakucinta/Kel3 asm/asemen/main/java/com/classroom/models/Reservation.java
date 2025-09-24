package com.classroom.models;

import java.time.LocalDateTime;

public class Reservation {
    private Room reservedRoom;
    private User user;
    private LocalDateTime reservationDateTime;
    private LocalDateTime endDateTime;

    public Reservation(Room reservedRoom, User user, LocalDateTime reservationDateTime, LocalDateTime endDateTime) {
        this.reservedRoom = reservedRoom;
        this.user = user;
        this.reservationDateTime = reservationDateTime;
        this.endDateTime = endDateTime;
    }

    public Room getReservedRoom() {
        return reservedRoom;
    }

    public User getUser() {
        return user;
    }

    public LocalDateTime getReservationDateTime() {
        return reservationDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public boolean cancelReservation() {
        // Logic to cancel the reservation
        return true; // Return true if cancellation is successful
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservedRoom=" + reservedRoom +
                ", user=" + user +
                ", reservationDateTime=" + reservationDateTime +
                ", endDateTime=" + endDateTime +
                '}';
    }
}