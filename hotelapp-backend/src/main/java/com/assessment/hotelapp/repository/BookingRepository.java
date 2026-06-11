package com.assessment.hotelapp.repository;

import com.assessment.hotelapp.entity.Booking;
import com.assessment.hotelapp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Recupera tutte le prenotazioni CONFIRMED che si sovrappongono a un certo periodo per una stanza specifica.
    // Una prenotazione si sovrappone se: checkIn della prenotazione < checkOut cercato
    //                                AND checkOut della prenotazione > checkIn cercato
    @Query("SELECT b FROM Booking b WHERE b.room = :room " +
           "AND b.status = 'CONFIRMED' " +
           "AND b.checkIn < :checkOut " +
           "AND b.checkOut > :checkIn")
    List<Booking> findOverlappingBookings(@Param("room") Room room,
                                          @Param("checkIn") LocalDate checkIn,
                                          @Param("checkOut") LocalDate checkOut);

    // BONUS: filtra le prenotazioni per email dell'ospite
    List<Booking> findByGuestEmail(String email);
}
