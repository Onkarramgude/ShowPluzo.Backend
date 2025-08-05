package Show.Pluzo.com.Controllers;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Show.Pluzo.com.Entity.Contact;
import Show.Pluzo.com.Entity.TicketBooking;
import Show.Pluzo.com.Entity.User;
import Show.Pluzo.com.Service.ContactService;
import Show.Pluzo.com.Service.TicketService;
import Show.Pluzo.com.Service.UserService;
import Show.Pluzo.com.repository.MovieRepo;
import Show.Pluzo.com.repository.TicketBookingRepo;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class Usercontroller {

    @Autowired
    private MovieRepo movieRepo;

    @Autowired
    private TicketBookingRepo ticketBookingRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private UserService emailSenderService;

    @Autowired
    private ContactService contactService;
    
    private String generateOtp() {
        return String.format("%06d", new Random().nextInt(999999));
    }

    // ✅ OTP REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.userExists(user.getEmail())) {
            return ResponseEntity.badRequest().body("❌ Email already registered");
        }

        String otp = generateOtp();
        user.setOtp(otp);

        userService.saveUser(user);
        emailSenderService.sendOtp(user.getEmail(), otp);
        return ResponseEntity.ok("✅ OTP sent to email");
    }

    // ✅ LOGIN REQUEST
    @PostMapping("/login")
    public ResponseEntity<?> loginRequest(@RequestParam String email) {
        User user = userService.findByEmail(email);
        if (user == null) return ResponseEntity.badRequest().body("❌ User not found");

        String otp = generateOtp();
        userService.updateOtp(email, otp);
        emailSenderService.sendOtp(email, otp);

        return ResponseEntity.ok("✅ Login OTP sent");
    }

    // ✅ LOGIN VERIFY
    @PostMapping("/login/verify")
    public ResponseEntity<?> loginVerify(@RequestParam String email, @RequestParam String otp) {
        boolean success = userService.verifyOtp(email, otp);
        if (success) {
            return ResponseEntity.ok("✅ Login successful");
        } else {
            return ResponseEntity.badRequest().body("❌ Invalid OTP");
        }
    }

    // 📅 Book Ticket
    @PostMapping("/book")
    public ResponseEntity<?> bookTicket(@RequestBody TicketBooking booking) {
        if (booking.getSeatCount() <= 0 || booking.getMovieName() == null) {
            return ResponseEntity.badRequest().body("❌ Invalid booking data");
        }

        booking.setStatus("booked");
        TicketBooking saved = ticketBookingRepository.save(booking);
        return ResponseEntity.ok(saved);
    }

    // 📅 Upcoming Tickets
    @GetMapping("/tickets/{username}")
    public ResponseEntity<List<TicketBooking>> getUpcomingTickets(@PathVariable String username) {
        List<TicketBooking> all = ticketBookingRepository.findByUsername(username);
        LocalDateTime now = LocalDateTime.now();

        List<TicketBooking> upcoming = all.stream()
                .filter(t -> "booked".equalsIgnoreCase(t.getStatus()) && t.getShowTime().isAfter(now))
                .collect(Collectors.toList());

        return ResponseEntity.ok(upcoming);
    }

    // 📜 Ticket History
    @GetMapping("/tickets/history/{username}")
    public ResponseEntity<List<TicketBooking>> getPastTickets(@PathVariable String username) {
        List<TicketBooking> all = ticketBookingRepository.findByUsername(username);
        LocalDateTime now = LocalDateTime.now();

        List<TicketBooking> history = all.stream()
                .filter(t -> "booked".equalsIgnoreCase(t.getStatus()) && t.getShowTime().isBefore(now))
                .collect(Collectors.toList());

        return ResponseEntity.ok(history);
    }

    // ❌ Cancel Ticket by Admin
    @DeleteMapping("/cancel/{ticketId}")
    public ResponseEntity<String> cancelTicket(@PathVariable Long ticketId) {
        Optional<TicketBooking> optional = ticketBookingRepository.findById(ticketId);
        if (optional.isEmpty()) {
            return ResponseEntity.status(404).body("❌ Ticket not found");
        }

        TicketBooking ticket = optional.get();
        if ("cancelled".equalsIgnoreCase(ticket.getStatus())) {
            return ResponseEntity.badRequest().body("⚠️ Already cancelled");
        }

        ticket.setStatus("cancelled");
        ticketBookingRepository.save(ticket);
        return ResponseEntity.ok("✅ Ticket cancelled");
    }

    // ❌ Cancel Ticket by User
    @DeleteMapping("/cancel-ticket/{ticketId}")
    public ResponseEntity<String> cancelUserTicket(
            @PathVariable Long ticketId,
            @RequestParam String username) {

        Optional<TicketBooking> optional = ticketBookingRepository.findById(ticketId);
        if (optional.isEmpty()) {
            return ResponseEntity.status(404).body("❌ Ticket not found");
        }

        TicketBooking ticket = optional.get();
        if (!ticket.getUsername().equals(username)) {
            return ResponseEntity.status(403).body("❌ Not your ticket");
        }

        if ("cancelled".equalsIgnoreCase(ticket.getStatus())) {
            return ResponseEntity.badRequest().body("⚠️ Already cancelled");
        }

        ticket.setStatus("cancelled");
        ticketBookingRepository.save(ticket);
        return ResponseEntity.ok("✅ Cancelled successfully");
    }

    // 📌 Get Booked Seats for a Show
    @GetMapping("/booked-seats")
    public ResponseEntity<List<String>> getBookedSeats(
            @RequestParam String movieName,
            @RequestParam String theaterLocation,
            @RequestParam String showTime) {

        LocalDateTime parsedShowTime = LocalDateTime.parse(showTime);
        List<TicketBooking> bookings = ticketBookingRepository
                .findByMovieNameAndTheaterLocationAndShowTime(movieName, theaterLocation, parsedShowTime);

        List<String> bookedSeats = bookings.stream()
                .filter(b -> b.getSelectedSeats() != null && !"cancelled".equalsIgnoreCase(b.getStatus()))
                .flatMap(b -> b.getSelectedSeats().stream())
                .collect(Collectors.toList());

        return ResponseEntity.ok(bookedSeats);
    }

    // 🔍 Admin: Get All Users
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
   
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String email) {
        User user = userService.findByEmail(email);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("❌ User not found");
        }

        String otp = generateOtp();
        userService.updateOtp(email, otp);
        emailSenderService.sendOtp(email, otp);

        return ResponseEntity.ok("✅ OTP sent to your email for password reset");
    }
    
    @PostMapping("/contact")
    public ResponseEntity<String> submitContact(@RequestBody Contact contact) {
        if (contact.getName() == null || contact.getEmail() == null || contact.getMessage() == null) {
            return ResponseEntity.badRequest().body("❌ All fields are required");
        }

        contactService.saveMessage(contact);
        return ResponseEntity.ok("✅ Message received successfully!");
    }
    
   
}