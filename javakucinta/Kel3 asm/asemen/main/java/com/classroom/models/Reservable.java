package com.classroom.models;

public interface Reservable {
    boolean isAvailable();
    void reserve();
    void cancelReservation();
}