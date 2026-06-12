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
  templateUrl: './room-list.component.html',
})
export class RoomListComponent implements OnInit {
  rooms: Room[] = [];
  isLoading = false;
  errorMessage = '';
  filterForm: FormGroup;

  // TODO: iniettare RoomService, Router e FormBuilder nel costruttore
  constructor(
    private roomService: RoomService,
    private router: Router,
    private fb: FormBuilder,
  ) {
    // TODO: inizializzare filterForm con i campi checkIn e checkOut (valori iniziali stringa vuota)
    this.filterForm = this.fb.group({
      checkIn: [''],
      checkOut: [''],
    });
  }

  ngOnInit(): void {
    // TODO: al caricamento del componente, chiamare loadAllRooms()
    this.loadAllRooms();
  }

  /**
   * TODO: implementare il metodo che carica tutte le stanze tramite RoomService
   * e le assegna a this.rooms
   * Gestire isLoading e errorMessage
   */
  loadAllRooms(): void {
    // TODO
    this.isLoading = true;
    this.errorMessage = '';
    this.roomService.getRooms().subscribe({
      next: (data) => {
        this.isLoading = false;
        this.rooms = data;
      },
      error: (err) => {
        this.isLoading = false;
        this.errorMessage = 'Errore caricando le stanze';
        console.error(this.errorMessage, err);
      },
    });
  }

  /**
   * TODO: implementare il metodo che filtra le stanze disponibili
   * Deve leggere i valori checkIn e checkOut dal filterForm
   * e chiamare RoomService.getAvailableRooms()
   * Se i campi non sono valorizzati, mostrare un messaggio di errore
   */
  searchAvailable(): void {
    // TODO
    const checkIn = this.filterForm.value.checkIn;
    const checkOut = this.filterForm.value.checkOut;
    if (!checkIn || !checkOut) {
      this.errorMessage = 'Inserire sia la data di check-in che di check-out.';
      return;
    }
    this.isLoading = true;
    this.errorMessage = '';
    this.roomService.getAvailableRooms(checkIn, checkOut).subscribe({
      next: (data) => {
        this.isLoading = false;
        this.rooms = data;
      },
      error: (err) => {
        this.isLoading = false;
        this.errorMessage = 'Errore caricando le stanze disponibili';
        console.error(this.errorMessage, err);
      },
    });
  }

  /**
   * TODO: implementare il metodo che resetta il filtro
   * e ricarica tutte le stanze
   */
  resetFilter(): void {
    // TODO
    this.filterForm.reset({
      checkIn: '',
      checkOut: '',
    });
    this.loadAllRooms();
  }

  /**
   * TODO: implementare la navigazione verso /book/:roomId
   * quando l'utente clicca "Prenota"
   */
  goToBook(roomId: number): void {
    // TODO: usa Router per navigare a /book/:roomId
    this.router.navigate(['/book', roomId]);
  }
}
