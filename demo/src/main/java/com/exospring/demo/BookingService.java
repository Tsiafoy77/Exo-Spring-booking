package com.exospring.demo;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    private final List<Reservation> bookings = new ArrayList<>();

    public List<Reservation> getAllBookings() {
        // On retourne une copie pour éviter les modifications directes depuis l'extérieur
        return new ArrayList<>(bookings);
    }

    public boolean isRoomAvailable(int roomNumber, LocalDate date) {
        for (Reservation b : bookings) {
            if (b.getRoomNumber() == roomNumber && b.getBookingDate().equals(date)) {
                return false;
            }
        }
        return true;
    }

    public Reservation addBooking(Reservation reservation) {
        if (reservation.getRoomNumber() < 1 || reservation.getRoomNumber() > 9) {
            throw new IllegalArgumentException("Le numéro de chambre doit être entre 1 et 9");
        }

        if (!isRoomAvailable(reservation.getRoomNumber(), reservation.getBookingDate())) {
            throw new IllegalStateException("Cette chambre est déjà réservée à cette date");
        }

        bookings.add(reservation);
        return reservation;
    }
}