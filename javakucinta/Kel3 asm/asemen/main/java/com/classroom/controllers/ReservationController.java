package com.classroom.controllers;

import com.classroom.models.Reservation;
import com.classroom.models.Room;
import com.classroom.models.User;
import com.classroom.utils.ErrorHandler;
import com.classroom.utils.NotificationUtil;

import java.util.List;

public class ReservationController {

    private List<Reservation> reservations;
    private List<Room> rooms;

    public ReservationController(List<Room> rooms) {
        this.rooms = rooms;
        this.reservations = new ArrayList<>();
    }

    public boolean createReservation(User user, Room room, String date, String time) {
        if (room.isAvailable(date, time)) {
            Reservation reservation = new Reservation(room, user, date, time);
            reservations.add(reservation);
            NotificationUtil.sendReservationConfirmation(user, reservation);
            return true;
        } else {
            ErrorHandler.handleError("Room is not available for the selected date and time.");
            return false;
        }
    }

    public boolean cancelReservation(Reservation reservation) {
        if (reservations.remove(reservation)) {
            NotificationUtil.sendCancellationNotification(reservation.getUser(), reservation);
            return true;
        } else {
            ErrorHandler.handleError("Reservation not found.");
            return false;
        }
    }

    public List<Reservation> getUserReservations(User user) {
        return reservations.stream()
                .filter(reservation -> reservation.getUser().equals(user))
                .collect(Collectors.toList());
    }

    public List<Reservation> getAllReservations() {
        return reservations;
    }
}