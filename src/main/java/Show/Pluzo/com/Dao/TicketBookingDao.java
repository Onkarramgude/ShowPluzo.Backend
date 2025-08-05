package Show.Pluzo.com.Dao;

import Show.Pluzo.com.Entity.TicketBooking;
import Show.Pluzo.com.Service.TicketBookingService;

import Show.Pluzo.com.repository.TicketBookingRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class TicketBookingDao implements TicketBookingService {

    @Autowired
    private TicketBookingRepo ticketBookingRepo;

    @Override
    public TicketBooking bookTicket(TicketBooking booking) {
        return ticketBookingRepo.save(booking);
    }

    @Override
    public List<TicketBooking> getAllBookings() {
        return ticketBookingRepo.findAll();
    }

    @Override
    public List<TicketBooking> getBookingsByUsername(String username) {
        return ticketBookingRepo.findByUsername(username);
    }

    @Override
    public boolean deleteTicketById(Long ticketId) {
        if (ticketBookingRepo.existsById(ticketId)) {
            ticketBookingRepo.deleteById(ticketId);
            return true;
        }
        return false;
    }
	
  
}