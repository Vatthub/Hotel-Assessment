package com.assessment.hotelapp.controller;

import com.assessment.hotelapp.entity.Room;
import com.assessment.hotelapp.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

// TODO: aggiungere le annotazioni necessarie per rendere questa classe un REST controller
//       e impostare il base path "/rooms"

public class RoomController {

    // TODO: iniettare RoomService

    /**
     * TODO: implementare l'endpoint che restituisce tutte le stanze
     * Metodo HTTP: GET
     * Path: /rooms
     */
    public List<Room> getAllRooms() {
        // TODO
        return null;
    }

    /**
     * TODO: implementare l'endpoint che restituisce le stanze disponibili
     * Metodo HTTP: GET
     * Path: /rooms/available
     * Parametri query: checkIn (LocalDate, formato "yyyy-MM-dd"), checkOut (LocalDate, formato "yyyy-MM-dd")
     *
     * Suggerimento: usa @RequestParam e @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
     */
    public List<Room> getAvailableRooms(/* TODO: parametri */ ) {
        // TODO
        return null;
    }
}
