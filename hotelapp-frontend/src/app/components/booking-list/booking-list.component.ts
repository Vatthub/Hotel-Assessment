import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BookingService } from '../../services/booking.service';
import { Booking } from '../../models/models';

@Component({
  selector: 'app-booking-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './booking-list.component.html'
})
export class BookingListComponent implements OnInit {

  bookings: Booking[] = [];
  isLoading = false;
  errorMessage = '';

  // TODO: iniettare BookingService nel costruttore
  constructor(/* TODO */) {}

  ngOnInit(): void {
    // TODO: al caricamento del componente, chiamare loadBookings()
  }

  /**
   * TODO: implementare il metodo che carica tutte le prenotazioni
   * tramite BookingService.getBookings()
   * Gestire isLoading e errorMessage
   */
  loadBookings(): void {
    // TODO
  }

  /**
   * TODO: implementare la cancellazione di una prenotazione
   *
   * Logica:
   * 1. Chiedere conferma all'utente con window.confirm()
   * 2. Se confermato, chiamare BookingService.cancelBooking(id)
   * 3. In caso di successo, aggiornare la prenotazione nella lista locale
   *    (cambia lo status in CANCELLED senza ricaricare tutto)
   * 4. In caso di errore, mostrare errorMessage
   */
  cancelBooking(id: number): void {
    // TODO
  }
}
