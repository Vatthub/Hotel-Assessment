import { Routes } from '@angular/router';
import { RoomListComponent } from './components/room-list/room-list.component';
import { BookingFormComponent } from './components/booking-form/booking-form.component';
import { BookingListComponent } from './components/booking-list/booking-list.component';

// Le rotte sono già configurate — non devi modificarle.
export const routes: Routes = [
  { path: '', redirectTo: 'rooms', pathMatch: 'full' },
  { path: 'rooms', component: RoomListComponent },
  { path: 'book/:roomId', component: BookingFormComponent },
  { path: 'bookings', component: BookingListComponent }
];
