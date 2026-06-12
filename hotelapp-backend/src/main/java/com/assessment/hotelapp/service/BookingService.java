package com.assessment.hotelapp.service;

import com.assessment.hotelapp.entity.Booking;
import com.assessment.hotelapp.entity.Guest;
import com.assessment.hotelapp.entity.Room;
import com.assessment.hotelapp.repository.BookingRepository;
import com.assessment.hotelapp.repository.GuestRepository;
import com.assessment.hotelapp.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    // TODO: iniettare BookingRepository, RoomRepository e GuestRepository
    private BookingRepository bookingRepository;
    private RoomRepository roomRepository;
    private GuestRepository guestRepository;

    public BookingService(RoomRepository roomRepository, BookingRepository bookingRepository, GuestRepository guestRepository) {
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
        this.guestRepository = guestRepository;
    }

    /**
     * TODO: implementare il metodo che restituisce tutte le prenotazioni
     */
    public List<Booking> getAllBookings() {
        // TODO
        return bookingRepository.findAll();
    }

    /**
     * TODO: implementare il metodo che restituisce le prenotazioni di un ospite
     * cercando per email. Se email è null o vuota, restituire tutte le prenotazioni.
     * Questo è il metodo usato dall'endpoint con il parametro opzionale ?guestEmail=...
     */
    public List<Booking> getBookingsByGuestEmail(String email) {
        // TODO
        return bookingRepository.findByGuestEmail(email);
    }

    /**
     * TODO: implementare la creazione di una prenotazione.
     *
     * Logica da implementare:
     * 1. Verificare che la stanza con roomId esista (se non esiste, lanciare ResponseStatusException con 404)
     * 2. Verificare che l'ospite con guestId esista (se non esiste, lanciare ResponseStatusException con 404)
     * 3. Verificare che checkIn sia prima di checkOut
     *    (se non è così, lanciare ResponseStatusException con 400 e un messaggio esplicativo)
     * 4. Verificare che la stanza non sia già occupata nel periodo (usa BookingRepository.findOverlappingBookings)
     *    (se è occupata, lanciare ResponseStatusException con 409)
     * 5. Creare e salvare la nuova prenotazione con status CONFIRMED
     */
    public Booking createBooking(Long roomId, Long guestId, LocalDate checkIn, LocalDate checkOut) {
        // TODO

        Room room = roomRepository.findById(roomId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Stanza con id: " + roomId + " non trovata"));

        Guest guest = guestRepository.findById(guestId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Guest con id: " + guestId + " non trovato"));

        if(checkIn == null || checkOut == null || checkIn.isBefore(checkOut)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La data di CheckIn deve essere prima della data di CheckOut");
        }

        List<Booking> overlappingBookings = bookingRepository.findOverlappingBookings(room, checkIn, checkOut);
        if(!overlappingBookings.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La stanza selezionata è già occupata nel periodo");
        }
        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setGuest(guest);
        booking.setCheckIn(checkIn);
        booking.setCheckOut(checkOut);
        booking.setStatus(Booking.BookingStatus.CONFIRMED);

        return bookingRepository.save(booking);
    }

    /**
     * TODO: implementare la cancellazione di una prenotazione.
     *
     * Logica:
     * 1. Trovare la prenotazione per id (se non esiste, lanciare ResponseStatusException con 404)
     * 2. Cambiare lo status in CANCELLED
     * 3. Salvare e restituire la prenotazione aggiornata
     */
    public Booking cancelBooking(Long id) {
        // TODO
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Prenotazione con id: " + id + " non trovata"));
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }
}
