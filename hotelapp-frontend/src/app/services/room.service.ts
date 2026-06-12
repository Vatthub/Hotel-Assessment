import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Room } from '../models/models';

@Injectable({
  providedIn: 'root',
})
export class RoomService {
  private apiUrl = 'http://localhost:8080/rooms';

  // TODO: iniettare HttpClient nel costruttore
  constructor(private http: HttpClient) {}

  /**
   * TODO: implementare il metodo che chiama GET /rooms
   * e restituisce un Observable<Room[]>
   */
  getRooms(): Observable<Room[]> {
    // TODO
    return this.http.get<Room[]>(this.apiUrl);
  }

  /**
   * TODO: implementare il metodo che chiama GET /rooms/available
   * passando checkIn e checkOut come query params
   *
   * Suggerimento: usa HttpParams per costruire i parametri
   * Esempio: new HttpParams().set('checkIn', checkIn).set('checkOut', checkOut)
   */
  getAvailableRooms(checkIn: string, checkOut: string): Observable<Room[]> {
    // TODO
    let params = new HttpParams().set('checkIn', checkIn).set('checkOut', checkOut);
    return this.http.get<Room[]>(`${this.apiUrl}/available`, { params });
  }
}
