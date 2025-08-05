package Show.Pluzo.com.Dao;

import Show.Pluzo.com.Entity.Ticket;
import Show.Pluzo.com.Entity.TicketBooking;
import Show.Pluzo.com.repository.TicketRepo;
import Show.Pluzo.com.Service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class TicketDao implements TicketService {

    @Autowired
    private TicketRepo ticketRepo;

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepo.findAll(); // Only called once
    }


    @Override
    public Ticket saveTicket(Ticket ticket) {
        return ticketRepo.save(ticket);
    }

 // In TicketServiceImpl.java
    @Override
    public List<Ticket> getTicketsByUsername(String username) {
        return ticketRepo.findByUsername(username);
    }


	@Override
	public List<TicketBooking> getAllBookings() {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Ticket bookTicket(Ticket ticket) {
		// TODO Auto-generated method stub
		return null;
	}


	
	@Override
    public boolean cancelTicket(Long ticketId, String username) {
        Optional<Ticket> optionalTicket = ticketRepo.findById(ticketId);

        if (optionalTicket.isPresent()) {
            Ticket ticket = optionalTicket.get();

            if (!ticket.getUsername().equalsIgnoreCase(username)) {
                return false; // ❌ Ticket doesn't belong to the user
            }

            if ("cancelled".equalsIgnoreCase(ticket.getStatus())) {
                return false; // ❌ Already cancelled
            }

            ticket.setStatus("cancelled");
            ticketRepo.save(ticket);
            return true;
        }

        return false; // ❌ Ticket not found
    }
	
}
