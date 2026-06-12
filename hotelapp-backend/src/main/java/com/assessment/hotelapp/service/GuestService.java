package com.assessment.hotelapp.service;

import com.assessment.hotelapp.entity.Guest;
import com.assessment.hotelapp.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// Questo service è già implementato — non devi modificarlo.
@Service
public class GuestService {

    @Autowired
    private GuestRepository guestRepository;

    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }
}
