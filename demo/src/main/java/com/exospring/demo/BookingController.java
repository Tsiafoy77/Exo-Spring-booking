package com.exospring.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // 5-a : Lister toutes les réservations
    @GetMapping
    public List<Reservation> getAll() {
        return bookingService.getAllBookings();
    }

    // 5-b, 5-c, 5-d : Créer une réservation avec vérifications
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Reservation reservation) {
        try {
            Reservation saved = bookingService.addBooking(reservation);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            // Chambre invalide (pas 1-9)
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (IllegalStateException e) {
            // Chambre déjà prise
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            // Autres erreurs inattendues
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur serveur : " + e.getMessage());
        }
    }
}