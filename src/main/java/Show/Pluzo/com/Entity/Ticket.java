package Show.Pluzo.com.Entity;

import javax.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "tickets")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // Prevent JSON errors with LAZY fetch
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ Each ticket belongs to one movie
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movies movie;

    @Column(nullable = false)
    private String theaterLocation;

    @Column(nullable = false)
    private LocalDateTime showTime;

    private String seatType; // front, middle, back

    private int seatCount;

    private double ticketPrice;

    private double totalPrice;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String status = "booked";

    public Ticket() {}

    public Ticket(Movies movie, String theaterLocation, LocalDateTime showTime,
                  String seatType, int seatCount, double ticketPrice, String username) {
        this.movie = movie;
        this.theaterLocation = theaterLocation;
        this.showTime = showTime;
        this.seatType = seatType;
        this.seatCount = seatCount;
        this.ticketPrice = ticketPrice;
        this.username = username;
        this.totalPrice = calculateTotalPrice();
    }

    @PrePersist
    @PreUpdate
    public void updateTotalPrice() {
        this.totalPrice = calculateTotalPrice();
    }

    public double calculateTotalPrice() {
        double rate = ticketPrice;
        if (seatType != null) {
            switch (seatType.toLowerCase()) {
                case "middle":
                    rate += 30;
                    break;
                case "back":
                    rate += 50;
                    break;
            }
        }
        return seatCount * rate;
    }

    // ✅ Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Movies getMovie() { return movie; }
    public void setMovie(Movies movie) { this.movie = movie; }

    public String getTheaterLocation() { return theaterLocation; }
    public void setTheaterLocation(String theaterLocation) { this.theaterLocation = theaterLocation; }

    public LocalDateTime getShowTime() { return showTime; }
    public void setShowTime(LocalDateTime showTime) { this.showTime = showTime; }

    public String getSeatType() { return seatType; }
    public void setSeatType(String seatType) { this.seatType = seatType; }

    public int getSeatCount() { return seatCount; }
    public void setSeatCount(int seatCount) { this.seatCount = seatCount; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public double getTotalPrice() { return totalPrice; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Ticket [id=" + id + ", movie=" + movie + ", theaterLocation=" + theaterLocation +
                ", showTime=" + showTime + ", seatType=" + seatType + ", seatCount=" + seatCount +
                ", ticketPrice=" + ticketPrice + ", totalPrice=" + totalPrice +
                ", username=" + username + ", status=" + status + "]";
    }
}
