package com.assessment.hotelapp.config;

import com.assessment.hotelapp.entity.Booking;
import com.assessment.hotelapp.entity.Guest;
import com.assessment.hotelapp.entity.Room;
import com.assessment.hotelapp.repository.BookingRepository;
import com.assessment.hotelapp.repository.GuestRepository;
import com.assessment.hotelapp.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

// Questo file è già implementato — popola il database con dati di esempio all'avvio.
@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadData(RoomRepository roomRepository,
                                      GuestRepository guestRepository,
                                      BookingRepository bookingRepository) {
        return args -> {
            // Stanze
            Room r1 = roomRepository.save(new Room(null, "101", Room.RoomType.SINGLE, 80.0, "Camera singola vista cortile"));
            Room r2 = roomRepository.save(new Room(null, "102", Room.RoomType.DOUBLE, 120.0, "Camera doppia con balcone"));
            Room r3 = roomRepository.save(new Room(null, "201", Room.RoomType.SUITE, 250.0, "Suite panoramica al secondo piano"));
            Room r4 = roomRepository.save(new Room(null, "202", Room.RoomType.DOUBLE, 110.0, "Camera doppia standard"));
            Room r5 = roomRepository.save(new Room(null, "103", Room.RoomType.SINGLE, 75.0, "Camera singola economica"));

            // Ospiti
            Guest g1 = guestRepository.save(new Guest(null, "Marco", "Rossi", "marco.rossi@email.com"));
            Guest g2 = guestRepository.save(new Guest(null, "Laura", "Bianchi", "laura.bianchi@email.com"));
            Guest g3 = guestRepository.save(new Guest(null, "Andrea", "Verdi", "andrea.verdi@email.com"));

            // Prenotazione esistente (per testare la logica di disponibilità)
            bookingRepository.save(new Booking(null, r2, g1,
                    LocalDate.now().plusDays(2),
                    LocalDate.now().plusDays(5),
                    Booking.BookingStatus.CONFIRMED));

            bookingRepository.save(new Booking(null, r3, g2,
                    LocalDate.now().minusDays(3),
                    LocalDate.now().plusDays(1),
                    Booking.BookingStatus.CONFIRMED));

            System.out.println("✅ Dati di esempio caricati correttamente.");
        };
    }
}
