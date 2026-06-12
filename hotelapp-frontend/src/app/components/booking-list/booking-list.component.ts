import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BookingService } from '../../services/booking.service';
import { Booking } from '../../models/models';

@Component({
  selector: 'app-booking-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './booking-list.component.html',
})
export class BookingListComponent implements OnInit {
  bookings: Booking[] = [];
  isLoading = false;
  errorMessage = '';

  // TODO: iniettare BookingService nel costruttore
  constructor(private bookingService: BookingService) {}

  ngOnInit(): void {
    // TODO: al caricamento del componente, chiamare loadBookings()
    this.loadBookings();
  }

  /**
   * TODO: implementare il metodo che carica tutte le prenotazioni
   * tramite BookingService.getBookings()
   * Gestire isLoading e errorMessage
   */
  loadBookings(): void {
    // TODO
    this.isLoading = true;
    this.errorMessage = '';
    this.bookingService.getBookings().subscribe({
      next: (data) => {
        this.isLoading = false;
        this.bookings = data;
      },
      error: (err) => {
        this.isLoading = false;
        this.errorMessage = 'Errore caricando le prenotazioni';
        console.error(this.errorMessage, err);
      },
    });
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
    if (!window.confirm('Vuoi davvero cancellare questa prenotazione?')) {
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';

    this.bookingService.cancelBooking(id).subscribe({
      next: () => {
        this.isLoading = false;
        this.bookings = this.bookings.map((booking) =>
          booking.id === id ? { ...booking, status: 'CANCELLED' } : booking,
        );
      },

      error: (error) => {
        this.isLoading = false;
        this.errorMessage = 'Errore cancellando la prenotazione';
        console.error(this.errorMessage, error);
      },
    });
  }
}
