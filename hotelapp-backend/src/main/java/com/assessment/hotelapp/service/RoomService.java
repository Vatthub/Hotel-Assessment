package com.assessment.hotelapp.service;

import com.assessment.hotelapp.entity.Booking;
import com.assessment.hotelapp.entity.Room;
import com.assessment.hotelapp.repository.BookingRepository;
import com.assessment.hotelapp.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RoomService {

    // TODO: iniettare RoomRepository e BookingRepository tramite @Autowired o constructor injection


    /**
     * TODO: implementare il metodo che restituisce tutte le stanze
     */
    public List<Room> getAllRooms() {
        // TODO: usare il repository per recuperare tutte le stanze
        return null;
    }

    /**
     * TODO: implementare il metodo che restituisce le stanze disponibili
     * nel periodo indicato da checkIn a checkOut.
     *
     * Logica da implementare:
     * 1. Recupera tutte le stanze
     * 2. Per ogni stanza, controlla se esistono prenotazioni CONFIRMED
     *    che si sovrappongono alle date richieste (usa BookingRepository.findOverlappingBookings)
     * 3. Restituisce solo le stanze senza sovrapposizioni
     *
     * Suggerimento: puoi usare Stream e filter()
     */
    public List<Room> getAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        // TODO
        return null;
    }
}
