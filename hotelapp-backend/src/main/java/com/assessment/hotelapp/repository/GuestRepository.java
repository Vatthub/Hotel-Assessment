package com.assessment.hotelapp.repository;

import com.assessment.hotelapp.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
    // Nessun metodo aggiuntivo necessario qui
}
