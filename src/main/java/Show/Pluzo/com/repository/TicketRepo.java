package Show.Pluzo.com.repository;

import Show.Pluzo.com.Entity.Ticket;
import Show.Pluzo.com.Entity.TicketBooking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TicketRepo extends JpaRepository<Ticket, Long> {

    // Optional: Enable if you prefer direct query
    List<Ticket> findByUsername(String username);

}
