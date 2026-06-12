package com.assessment.hotelapp.controller;

import com.assessment.hotelapp.entity.Booking;
import com.assessment.hotelapp.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

// TODO: aggiungere le annotazioni necessarie per rendere questa classe un REST controller
//       e impostare il base path "/bookings"
@CrossOrigin
@RestController
@RequestMapping("/bookings")
public class BookingController {

    // TODO: iniettare BookingService
    private BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    /**
     * TODO: implementare l'endpoint per ottenere tutte le prenotazioni,
     * con parametro opzionale ?guestEmail=... per filtrare per ospite
     * Metodo HTTP: GET
     * Path: /bookings
     *
     * Suggerimento: usa @RequestParam(required = false)
     */
    @GetMapping
    public List<Booking> getBookings(@RequestParam(required = false) String guestEmail) {
        // TODO
        if (guestEmail == null) {
            return bookingService.getAllBookings();
        }
        else {
            return bookingService.getBookingsByGuestEmail(guestEmail);
        }
        }

    /**
     * TODO: implementare l'endpoint per creare una nuova prenotazione
     * Metodo HTTP: POST
     * Path: /bookings
     * Status risposta atteso: 201 CREATED
     *
     * Il body JSON in ingresso ha questa struttura:
     * {
     *   "roomId": 1,
     *   "guestId": 2,
     *   "checkIn": "2024-06-01",
     *   "checkOut": "2024-06-05"
     * }
     *
     * Suggerimento: ricevi il body come Map<String, String> e converti i valori
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking createBooking(@RequestBody Map<String, String> body) {
        // TODO: estrarre roomId, guestId, checkIn, checkOut dal body
        //       e chiamare il service

        Long roomId = Long.valueOf(body.get("roomId"));
        Long guestId = Long.valueOf(body.get("guestId"));
        LocalDate checkIn = LocalDate.parse(body.get("checkIn"));
        LocalDate checkOut = LocalDate.parse(body.get("checkOut"));

        return bookingService.createBooking(roomId, guestId, checkIn, checkOut);
    }

    /**
     * TODO: implementare l'endpoint per cancellare una prenotazione
     * Metodo HTTP: PUT
     * Path: /bookings/{id}/cancel
     *
     * Suggerimento: usa @PathVariable per l'id
     */
    @PutMapping("/{id}/cancel")
    public Booking cancelBooking(@PathVariable Long id) {
        // TODO
        return bookingService.cancelBooking(id);
    }
}
