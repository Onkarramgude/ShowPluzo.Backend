package Show.Pluzo.com.Entity;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ticket_booking")
public class TicketBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String movieName;
    private String theaterLocation;
    private LocalDateTime showTime;
    private String seatType;
    private int seatCount;
    private int amount;
    private String currency;
    private String receipt;
    @ElementCollection
    private List<String> selectedSeats;

    private String status; // e.g., "cancelled" or null

    private double ticketPrice;
    private double totalPrice;
    
    @Column(name = "payment_id")
    private String paymentId;

    private String username;

    @Transient
    private String showStatus; // Not stored in DB, for frontend only

    // Constructors
    public TicketBooking() {}

    public TicketBooking(String movieName, String theaterLocation, LocalDateTime showTime,
                         String seatType, int seatCount, double ticketPrice, String username) {
        this.movieName = movieName;
        this.theaterLocation = theaterLocation;
        this.showTime = showTime;
        this.seatType = seatType;
        this.seatCount = seatCount;
        this.ticketPrice = ticketPrice;
        this.username = username;
        this.totalPrice = calculateTotalPrice();
    }

    // Total price logic
    public double calculateTotalPrice() {
        double rate = ticketPrice;
        switch (seatType.toLowerCase()) {
            case "middle":
                rate += 30;
                break;
            case "back":
                rate += 50;
                break;
        }
        return seatCount * rate;
    }

    @PrePersist
    @PreUpdate
    public void updateTotalPrice() {
        this.totalPrice = calculateTotalPrice();
    }

    // Getters and setters

    public Long getId() { return id; }

    public String getMovieName() { return movieName; }

    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getTheaterLocation() { return theaterLocation; }

    public void setTheaterLocation(String theaterLocation) { this.theaterLocation = theaterLocation; }

    public LocalDateTime getShowTime() { return showTime; }

    public void setShowTime(LocalDateTime showTime) { this.showTime = showTime; }

    public String getSeatType() { return seatType; }

    public void setSeatType(String seatType) { this.seatType = seatType; }

    public int getSeatCount() { return seatCount; }

    public void setSeatCount(int seatCount) { this.seatCount = seatCount; }

    public List<String> getSelectedSeats() { return selectedSeats; }

    public void setSelectedSeats(List<String> selectedSeats) { this.selectedSeats = selectedSeats; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public double getTicketPrice() { return ticketPrice; }

    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public double getTotalPrice() { return totalPrice; }

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getPaymentId() { return paymentId; }

    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    // ✅ Show status (active / completed / cancelled) - dynamic
    public String getShowStatus() {
        if ("cancelled".equalsIgnoreCase(this.status)) {
            return "cancelled";
        } else if (this.showTime != null && this.showTime.isBefore(LocalDateTime.now())) {
            return "completed";
        } else {
            return "active";
        }
    }

    public void setShowStatus(String showStatus) {
        this.showStatus = showStatus; // not needed, just for completeness
    }
    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getReceipt() {
        return receipt;
    }

    public void setReceipt(String receipt) {
        this.receipt = receipt;
    }
    
}
