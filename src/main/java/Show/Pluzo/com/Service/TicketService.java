package Show.Pluzo.com.Service;

import Show.Pluzo.com.Entity.Ticket;
import Show.Pluzo.com.Entity.TicketBooking;

import java.util.List;

public interface TicketService {

    Ticket bookTicket(Ticket ticket);

    Ticket saveTicket(Ticket ticket);

    List<Ticket> getAllTickets();

    List<Ticket> getTicketsByUsername(String username);

	boolean cancelTicket(Long ticketId, String username);

	List<TicketBooking> getAllBookings();
	

}
