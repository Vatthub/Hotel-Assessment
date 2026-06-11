import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Booking, CreateBookingRequest } from '../models/models';

@Injectable({
  providedIn: 'root'
})
export class BookingService {

  private apiUrl = 'http://localhost:8080/bookings';

  // TODO: iniettare HttpClient nel costruttore
  constructor(/* TODO */) {}

  /**
   * TODO: implementare il metodo che chiama GET /bookings
   * Se guestEmail è valorizzato, aggiungilo come query param ?guestEmail=...
   * Restituisce Observable<Booking[]>
   */
  getBookings(guestEmail?: string): Observable<Booking[]> {
    // TODO
    return null as any;
  }

  /**
   * TODO: implementare il metodo che chiama POST /bookings
   * con il body della prenotazione
   * Restituisce Observable<Booking>
   */
  createBooking(booking: CreateBookingRequest): Observable<Booking> {
    // TODO
    return null as any;
  }

  /**
   * TODO: implementare il metodo che chiama PUT /bookings/{id}/cancel
   * Restituisce Observable<Booking>
   */
  cancelBooking(id: number): Observable<Booking> {
    // TODO
    return null as any;
  }
}
