import { Component } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';

// Questo componente è già implementato — non devi modificarlo.
@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  template: `
    <nav class="navbar">
      <div class="navbar-brand">🏨 HotelApp</div>
      <div class="navbar-links">
        <a routerLink="/rooms" routerLinkActive="active">Stanze</a>
        <a routerLink="/bookings" routerLinkActive="active">Prenotazioni</a>
      </div>
    </nav>
    <main class="container">
      <router-outlet />
    </main>
  `
})
export class AppComponent {}
