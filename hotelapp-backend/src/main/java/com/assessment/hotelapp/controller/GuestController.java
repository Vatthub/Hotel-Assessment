package com.assessment.hotelapp.controller;

import com.assessment.hotelapp.entity.Guest;
import com.assessment.hotelapp.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Questo controller è già implementato — non devi modificarlo.
@RestController
@RequestMapping("/guests")
public class GuestController {

    @Autowired
    private GuestService guestService;

    @GetMapping
    public List<Guest> getAllGuests() {
        return guestService.getAllGuests();
    }
}
