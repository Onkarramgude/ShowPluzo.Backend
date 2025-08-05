package Show.Pluzo.com.Controllers;

import Show.Pluzo.com.Entity.Contact;
import Show.Pluzo.com.Entity.Movies;
import Show.Pluzo.com.Entity.TicketBooking;
import Show.Pluzo.com.Entity.User;
import Show.Pluzo.com.Service.ContactService;
import Show.Pluzo.com.Service.MovieService;
import Show.Pluzo.com.Service.TicketBookingService;
import Show.Pluzo.com.Service.TicketService;
import Show.Pluzo.com.Service.UserService;
import Show.Pluzo.com.UrlValidator;
import Show.Pluzo.com.DTO.MovieDTO;
import Show.Pluzo.com.Entity.Theater;
import Show.Pluzo.com.Service.TheaterService;

import org.apache.commons.lang3.builder.ToStringSummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    @Autowired
    private TheaterService theaterService;

    @Autowired private MovieService movieService;
    @Autowired private TicketService ticketService;
    @Autowired private UserService userService;
    @Autowired private TicketBookingService ticketBookingService;
    @Autowired private ContactService contactService;
    private final String DEFAULT_POSTER = "/default-poster.jpg";

    // 🎬 Add Movie
    @PostMapping("/add")
    public ResponseEntity<?> addMovie(@RequestBody MovieDTO dto) {
        try {
            Movies movie = new Movies();
            movie.setTitle(dto.getTitle());
            movie.setDescription(dto.getDescription());
            movie.setDirector(dto.getDirector());
            movie.setGenre(dto.getGenre());
            movie.setReleaseDate(dto.getReleaseDate());
            movie.setYear(dto.getYear());
            movie.setDuration(dto.getDuration());

            if (dto.getPosterUrl() == null || dto.getPosterUrl().isBlank()) {
                movie.setPosterUrl(DEFAULT_POSTER);
            } else {
                movie.setPosterUrl(dto.getPosterUrl());
            }

            movie.setLanguages(dto.getLanguages());
            movie.setShowTimes(dto.getShowTimes());  // already in String format
            movie.setFrontSeatPrice(dto.getFrontSeatPrice());
            movie.setMiddleSeatPrice(dto.getMiddleSeatPrice());
            movie.setBackSeatPrice(dto.getBackSeatPrice());
            movie.setPrice(dto.getPrice());

            movie.setFrontSeatLimit(dto.getFrontSeatLimit());
            movie.setMiddleSeatLimit(dto.getMiddleSeatLimit());
            movie.setBackSeatLimit(dto.getBackSeatLimit());

            movie.setAvailableSeats();

            movieService.saveMovie(movie);

            return ResponseEntity.ok(Map.of("message", "✅ Movie added successfully"));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "❌ Failed to add movie", "error", e.getMessage()));
        }
    }


    @GetMapping("/all")
    public ResponseEntity<?> getAllMovies() {
        try {
            return ResponseEntity.ok(movieService.getAllMovies());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movies> getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMovie(@PathVariable Long id, @RequestBody MovieDTO updatedMovie) {
        Optional<Movies> optionalMovie = movieService.findById(id);
        if (optionalMovie.isPresent()) {
            Movies existing = optionalMovie.get();

            existing.setTitle(updatedMovie.getTitle());
            existing.setDescription(updatedMovie.getDescription());
            existing.setReleaseDate(updatedMovie.getReleaseDate());
            existing.setDirector(updatedMovie.getDirector());
            existing.setGenre(updatedMovie.getGenre());
            existing.setYear(updatedMovie.getYear());
            existing.setDuration(updatedMovie.getDuration());

            if (updatedMovie.getPosterUrl() == null || updatedMovie.getPosterUrl().isBlank()) {
                existing.setPosterUrl(DEFAULT_POSTER);
            } else {
                existing.setPosterUrl(updatedMovie.getPosterUrl());
            }

            existing.setFrontSeatPrice(updatedMovie.getFrontSeatPrice());
            existing.setMiddleSeatPrice(updatedMovie.getMiddleSeatPrice());
            existing.setBackSeatPrice(updatedMovie.getBackSeatPrice());
            existing.setPrice(updatedMovie.getPrice());

           
            existing.setShowTimes(updatedMovie.getShowTimes());


            existing.setLanguages(updatedMovie.getLanguages());
            existing.setFrontSeatLimit(updatedMovie.getFrontSeatLimit());
            existing.setMiddleSeatLimit(updatedMovie.getMiddleSeatLimit());
            existing.setBackSeatLimit(updatedMovie.getBackSeatLimit());

            // 👇 Theater update skipped — theaterIds removed from DTO

            movieService.saveMovie(existing);
            return ResponseEntity.ok(Map.of("message", "✅ Movie updated successfully"));
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", "❌ Movie not found"));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable Long id) {
        boolean deleted = movieService.deleteMovie(id);
        if (deleted)
            return ResponseEntity.ok("✅ Movie deleted successfully");
        else
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("❌ Movie not found");
    }


    @DeleteMapping("/deleteAll")
    public ResponseEntity<String> deleteAllMovies() {
        movieService.deleteAllMovies();
        return ResponseEntity.ok("✅ All movies deleted successfully");
    }

    @GetMapping("/fix-invalid-posters")
    public ResponseEntity<String> fixInvalidPosters() {
        List<Movies> allMovies = movieService.getAllMovies();
        int fixedCount = 0;

        for (Movies movie : allMovies) {
            if (movie.getPosterUrl() == null || !UrlValidator.isValidImageUrl(movie.getPosterUrl())) {
                movie.setPosterUrl(DEFAULT_POSTER);
                movieService.saveMovie(movie);
                fixedCount++;
            }
        }

        return ResponseEntity.ok("✅ Fixed " + fixedCount + " poster URLs");
    }

    @PutMapping("/updatePoster/{id}")
    public ResponseEntity<Movies> updatePoster(@PathVariable Long id, @RequestBody String newPosterUrl) {
        Optional<Movies> movieOpt = movieService.getMovieById(id);
        if (movieOpt.isPresent()) {
            Movies movie = movieOpt.get();
            movie.setPosterUrl(newPosterUrl);
            return ResponseEntity.ok(movieService.saveMovie(movie));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/admin/all-tickets")
    public ResponseEntity<List<TicketBooking>> getAllTickets() {
        List<TicketBooking> tickets = ticketBookingService.getAllBookings();
        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @GetMapping("/theaters")
    public ResponseEntity<List<String>> getPredefinedTheaters() {
        return ResponseEntity.ok(List.of("PVR Cinemas", "INOX", "Cinepolis", "Carnival", "Miraj"));
    }

    @GetMapping("/admin/all-theaters")
    public ResponseEntity<List<Theater>> getAllTheaters() {
        List<Theater> theaters = theaterService.getAllTheaters();
        return ResponseEntity.ok(theaters);
    }

    @PostMapping("/admin/add-theater")
    public ResponseEntity<Theater> addTheater(@RequestBody Theater theater) {
        Theater saved = theaterService.addTheater(theater);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/delete/admin/{id}")
    public ResponseEntity<?> deleteAdmin(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(404).body(Map.of("message", "User not found"));
        }
        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            return ResponseEntity.status(400).body(Map.of("message", "User is not an admin"));
        }

        if (userService.deleteUserById(id)) {
            return ResponseEntity.ok(Map.of("message", "Admin deleted successfully"));
        } else {
            return ResponseEntity.status(500).body(Map.of("message", "Failed to delete admin"));
        }
    }

    @GetMapping("/locations")
    public ResponseEntity<List<Theater>> getAllTheaterLocations() {
        List<Theater> theaters = theaterService.getAllTheaters();
        return ResponseEntity.ok(theaters);
    }

    @GetMapping("/{id}/showtimes")
    public ResponseEntity<List<String>> getShowtimesByMovieId(@PathVariable Long id) {
        Optional<Movies> movieOpt = movieService.getMovieById(id);
        if (movieOpt.isPresent()) {
            return ResponseEntity.ok(movieOpt.get().getShowTimes());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }
    }


    @GetMapping("/{id}/showtimes/grouped")
    public ResponseEntity<Map<Long, List<String>>> getShowtimesGroupedByTheater(@PathVariable Long id) {
        Optional<Movies> movieOpt = movieService.getMovieById(id);
        if (movieOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyMap());
        }

        Movies movie = movieOpt.get();
        List<String> showTimes = movie.getShowTimes();  // String times like "15:30", "18:00", etc.
        
        List<Theater> allTheaters = theaterService.getAllTheaters();
        Map<Long, List<String>> grouped = new HashMap<>();

        for (Theater theater : allTheaters) {
            grouped.put(theater.getId(), showTimes);  // ✅ Assign same showtimes to every theater
        }

        return ResponseEntity.ok(grouped);
    }
    @DeleteMapping("/user/cancel-ticket/{ticketId}")
    public ResponseEntity<String> cancelTicket(
        @PathVariable Long ticketId,
        @RequestParam String username
    ) {
        boolean cancelled = ticketService.cancelTicket(ticketId, username);
        if (cancelled) {
            return ResponseEntity.ok("Ticket cancelled successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ticket not found or already cancelled.");
        }
    }


 // ✅ GET all messages
 @GetMapping("/contact/messages")
 public ResponseEntity<List<Contact>> getAllContactMessages() {
     return ResponseEntity.ok(contactService.getAllMessages());
 }

 // ✅ DELETE a message
 @DeleteMapping("/contact/delete/{id}")
 public ResponseEntity<String> deleteContact(@PathVariable Long id) {
     contactService.deleteById(id);
     return ResponseEntity.ok("✅ Message deleted");
 }


}
