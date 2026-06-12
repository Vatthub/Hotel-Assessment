// Questi modelli sono già definiti — non devi modificarli.

export interface Room {
  id: number;
  roomNumber: string;
  type: 'SINGLE' | 'DOUBLE' | 'SUITE';
  pricePerNight: number;
  description: string;
}

export interface Guest {
  id: number;
  firstName: string;
  lastName: string;
  email: string;
}

export interface Booking {
  id: number;
  room: Room;
  guest: Guest;
  checkIn: string;   // formato "yyyy-MM-dd"
  checkOut: string;  // formato "yyyy-MM-dd"
  status: 'CONFIRMED' | 'CANCELLED';
}

export interface CreateBookingRequest {
  roomId: number;
  guestId: number;
  checkIn: string;
  checkOut: string;
}
