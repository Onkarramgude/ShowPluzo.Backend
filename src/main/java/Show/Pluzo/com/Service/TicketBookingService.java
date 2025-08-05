package Show.Pluzo.com.Service;

import Show.Pluzo.com.Entity.TicketBooking;
import java.util.List;


public interface TicketBookingService {
    TicketBooking bookTicket(TicketBooking booking);
    List<TicketBooking> getAllBookings();
    List<TicketBooking> getBookingsByUsername(String username);
	boolean deleteTicketById(Long ticketId);
	

}
