# HotelApp — Assessment Fullstack

## Descrizione

Devi completare un'applicazione fullstack per la gestione delle prenotazioni di un hotel.
Il frontend è sviluppato in **Angular**, il backend in **Spring Boot**.

---

## Prerequisiti

- Java 17+
- Node.js 18+ e npm
- Un IDE a tua scelta (IntelliJ, VS Code, Eclipse...)

---

## Come avviare il progetto

### Backend (Spring Boot)

```bash
cd hotelapp-backend
./mvnw spring-boot:run
```

Il backend parte su **http://localhost:9000**.
Per provare il funzionamento degli endpoint si usa swagger su **http://localhost:9000/swagger-ui/index.html**
Il database H2 in-memory viene popolato automaticamente con dati di esempio all'avvio.
Puoi esplorare il DB su: http://localhost:9000/h2-console (JDBC URL: `jdbc:h2:mem:hoteldb`)

### Frontend (Angular)

```bash
cd hotelapp-frontend
npm install
ng serve
```

Il frontend parte su **http://localhost:4200**.

---

## Cosa devi fare

Cerca tutti i commenti `// TODO` nei file sorgente: sono i punti in cui devi scrivere il codice.

### Backend

| File | Cosa implementare |
|------|-------------------|
| `CorsConfig.java` | Configurazione CORS per Angular |
| `RoomService.java` | `getAllRooms()`, `getAvailableRooms()` |
| `BookingService.java` | `getAllBookings()`, `getBookingsByGuestEmail()`, `createBooking()`, `cancelBooking()` |
| `RoomController.java` | Annotazioni REST, endpoint GET /rooms e GET /rooms/available |
| `BookingController.java` | Annotazioni REST, endpoint GET/POST /bookings e PUT /bookings/{id}/cancel |

### Frontend

| File | Cosa implementare |
|------|-------------------|
| `room.service.ts` | `getRooms()`, `getAvailableRooms()` con HttpClient |
| `booking.service.ts` | `getBookings()`, `createBooking()`, `cancelBooking()` con HttpClient |
| `room-list.component.ts` + `.html` | Lista stanze, filtro disponibilità, navigazione a form prenotazione |
| `booking-form.component.ts` + `.html` | Form reattivo per creare una prenotazione |
| `booking-list.component.ts` + `.html` | Tabella prenotazioni con possibilità di cancellare |

---

## Funzionalità attese

1. **Lista stanze** — visualizzare tutte le stanze con numero, tipo, prezzo e descrizione
2. **Filtro disponibilità** — inserendo checkIn e checkOut, vedere solo le stanze libere in quel periodo
3. **Prenota** — cliccando "Prenota" su una stanza, aprire il form per completare la prenotazione scegliendo ospite e date
4. **Lista prenotazioni** — visualizzare tutte le prenotazioni con ospite, stanza, date e stato
5. **Cancella prenotazione** — cancellare una prenotazione CONFIRMED (cambia stato in CANCELLED)

---

## Punti bonus

- Endpoint `GET /bookings?guestEmail=...` per filtrare le prenotazioni per email
- Messaggio "Nessuna stanza disponibile" se la lista è vuota
- Righe della tabella colorate in base allo stato (verde = CONFIRMED, rosso = CANCELLED)
- Aggiornamento locale della lista dopo la cancellazione senza ricaricare tutto

---

## Endpoint API di riferimento

| Metodo | Path | Descrizione |
|--------|------|-------------|
| GET | /rooms | Tutte le stanze |
| GET | /rooms/available?checkIn=yyyy-MM-dd&checkOut=yyyy-MM-dd | Stanze disponibili |
| GET | /bookings | Tutte le prenotazioni |
| GET | /bookings?guestEmail=... | Prenotazioni per email ospite (bonus) |
| POST | /bookings | Crea prenotazione |
| PUT | /bookings/{id}/cancel | Cancella prenotazione |
| GET | /guests | Lista ospiti (già implementato) |

---

Buon lavoro! 🏨
