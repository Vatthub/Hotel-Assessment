package com.assessment.hotelapp.repository;

import com.assessment.hotelapp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    // Nessun metodo aggiuntivo necessario qui — JpaRepository fornisce già findAll, findById, save, deleteById
}
