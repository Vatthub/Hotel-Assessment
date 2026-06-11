import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup } from '@angular/forms';
import { Router } from '@angular/router';
import { RoomService } from '../../services/room.service';
import { Room } from '../../models/models';

@Component({
  selector: 'app-room-list',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './room-list.component.html'
})
export class RoomListComponent implements OnInit {

  rooms: Room[] = [];
  isLoading = false;
  errorMessage = '';
  filterForm: FormGroup;

  // TODO: iniettare RoomService, Router e FormBuilder nel costruttore
  constructor(/* TODO */) {
    // TODO: inizializzare filterForm con i campi checkIn e checkOut (valori iniziali stringa vuota)
    this.filterForm = null as any;
  }

  ngOnInit(): void {
    // TODO: al caricamento del componente, chiamare loadAllRooms()
  }

  /**
   * TODO: implementare il metodo che carica tutte le stanze tramite RoomService
   * e le assegna a this.rooms
   * Gestire isLoading e errorMessage
   */
  loadAllRooms(): void {
    // TODO
  }

  /**
   * TODO: implementare il metodo che filtra le stanze disponibili
   * Deve leggere i valori checkIn e checkOut dal filterForm
   * e chiamare RoomService.getAvailableRooms()
   * Se i campi non sono valorizzati, mostrare un messaggio di errore
   */
  searchAvailable(): void {
    // TODO
  }

  /**
   * TODO: implementare il metodo che resetta il filtro
   * e ricarica tutte le stanze
   */
  resetFilter(): void {
    // TODO
  }

  /**
   * TODO: implementare la navigazione verso /book/:roomId
   * quando l'utente clicca "Prenota"
   */
  goToBook(roomId: number): void {
    // TODO: usa Router per navigare a /book/:roomId
  }
}
