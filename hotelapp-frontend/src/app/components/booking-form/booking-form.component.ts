import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { RoomService } from '../../services/room.service';
import { BookingService } from '../../services/booking.service';
import { GuestService } from '../../services/guest.service';
import { Room, Guest } from '../../models/models';

@Component({
  selector: 'app-booking-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './booking-form.component.html'
})
export class BookingFormComponent implements OnInit {

  room: Room | null = null;
  guests: Guest[] = [];
  bookingForm: FormGroup;
  errorMessage = '';
  successMessage = '';

  // TODO: iniettare nel costruttore:
  //   ActivatedRoute, Router, FormBuilder, RoomService, BookingService, GuestService
  constructor(/* TODO */) {
    // TODO: inizializzare bookingForm con i campi:
    //   - guestId (obbligatorio)
    //   - checkIn  (obbligatorio)
    //   - checkOut (obbligatorio)
    this.bookingForm = null as any;
  }

  ngOnInit(): void {
    // TODO:
    // 1. Leggere il parametro "roomId" dalla rotta con ActivatedRoute
    // 2. Caricare i dettagli della stanza tramite RoomService.getRooms()
    //    e trovare quella con l'id corrispondente
    //    (oppure gestirlo come preferisci)
    // 3. Caricare la lista degli ospiti tramite GuestService.getGuests()
    //    e assegnarla a this.guests
  }

  /**
   * TODO: implementare il submit del form
   *
   * Logica:
   * 1. Se il form non è valido, non fare nulla (o mostrare un errore)
   * 2. Costruire un oggetto CreateBookingRequest con i valori del form
   *    e il roomId della stanza corrente
   * 3. Chiamare BookingService.createBooking()
   * 4. In caso di successo: mostrare un messaggio e navigare a /bookings
   * 5. In caso di errore: mostrare errorMessage con il messaggio dell'errore
   */
  onSubmit(): void {
    // TODO
  }

  /**
   * TODO: implementare la navigazione back verso /rooms
   */
  goBack(): void {
    // TODO
  }
}
