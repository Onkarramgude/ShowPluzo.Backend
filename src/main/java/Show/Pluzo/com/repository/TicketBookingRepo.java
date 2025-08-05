package Show.Pluzo.com.repository;

import Show.Pluzo.com.Entity.TicketBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;




public interface TicketBookingRepo extends JpaRepository<TicketBooking, Long> {

    // ✅ Get all tickets for a user
    List<TicketBooking> findByUsername(String username);

    // ✅ For seat selection: find bookings for a show
    List<TicketBooking> findByMovieNameAndTheaterLocationAndShowTime(
        String movieName,
        String theaterLocation,
        LocalDateTime showTime
    );

    // ✅ Get all active (non-cancelled) tickets
    List<TicketBooking> findByStatus(String status);

    // ✅ Get active tickets for a user
    List<TicketBooking> findByUsernameAndStatus(String username, String status);

    // ✅ Get active + upcoming tickets only
    List<TicketBooking> findByStatusAndShowTimeAfter(String status, LocalDateTime now);

    // ✅ Get expired tickets for history
    List<TicketBooking> findByUsernameAndShowTimeBefore(String username, LocalDateTime now);

    // ✅ Get all upcoming bookings (admin)
    List<TicketBooking> findByShowTimeAfterAndStatus(LocalDateTime now, String status);
    
	
}

