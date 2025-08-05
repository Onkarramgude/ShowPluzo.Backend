// Movies.java
package Show.Pluzo.com.Entity;

import javax.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "movies")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Movies {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String director;
    private String genre;

    @Column(name = "release_date")
    private String releaseDate;

    private int year;
    private int duration;

    @Column(name = "poster_url", length = 10000)
    private String posterUrl;

    
    @ElementCollection
    @CollectionTable(name = "movies_languages", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "language")
    private List<String> languages = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "movie_show_times", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "show_time", length = 100)
    private List<String> showTimes = new ArrayList<>();
    @ManyToMany
    @JoinTable(
        name = "movie_theaters",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "theater_id")
    )
    private List<Theater> theaters = new ArrayList<>();

    @Column(name = "front_seat_price")
    private double frontSeatPrice;

    @Column(name = "middle_seat_price")
    private double middleSeatPrice;

    @Column(name = "back_seat_price")
    private double backSeatPrice;

    private double price;

    @Column(name = "front_seat_limit")
    private int frontSeatLimit;

    @Column(name = "middle_seat_limit")
    private int middleSeatLimit;

    @Column(name = "back_seat_limit")
    private int backSeatLimit;

    @Column(name = "front_available")
    private int frontAvailable;

    @Column(name = "middle_available")
    private int middleAvailable;

    @Column(name = "back_available")
    private int backAvailable;

    @PrePersist
    public void setAvailableSeats() {
        this.frontAvailable = this.frontSeatLimit;
        this.middleAvailable = this.middleSeatLimit;
        this.backAvailable = this.backSeatLimit;
    }

    // ✅ Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public List<String> getShowTimes() {
        return showTimes;
    }

    public void setShowTimes(List<String> showTimes) {
        this.showTimes = showTimes;
    }

    public List<Theater> getTheaters() {
        return theaters;
    }

    public void setTheaters(List<Theater> theaters) {
        this.theaters = theaters;
    }

    public double getFrontSeatPrice() {
        return frontSeatPrice;
    }

    public void setFrontSeatPrice(double frontSeatPrice) {
        this.frontSeatPrice = frontSeatPrice;
    }

    public double getMiddleSeatPrice() {
        return middleSeatPrice;
    }

    public void setMiddleSeatPrice(double middleSeatPrice) {
        this.middleSeatPrice = middleSeatPrice;
    }

    public double getBackSeatPrice() {
        return backSeatPrice;
    }

    public void setBackSeatPrice(double backSeatPrice) {
        this.backSeatPrice = backSeatPrice;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getFrontSeatLimit() {
        return frontSeatLimit;
    }

    public void setFrontSeatLimit(int frontSeatLimit) {
        this.frontSeatLimit = frontSeatLimit;
    }

    public int getMiddleSeatLimit() {
        return middleSeatLimit;
    }

    public void setMiddleSeatLimit(int middleSeatLimit) {
        this.middleSeatLimit = middleSeatLimit;
    }

    public int getBackSeatLimit() {
        return backSeatLimit;
    }

    public void setBackSeatLimit(int backSeatLimit) {
        this.backSeatLimit = backSeatLimit;
    }

    public int getFrontAvailable() {
        return frontAvailable;
    }

    public void setFrontAvailable(int frontAvailable) {
        this.frontAvailable = frontAvailable;
    }

    public int getMiddleAvailable() {
        return middleAvailable;
    }

    public void setMiddleAvailable(int middleAvailable) {
        this.middleAvailable = middleAvailable;
    }

    public int getBackAvailable() {
        return backAvailable;
    }

    public void setBackAvailable(int backAvailable) {
        this.backAvailable = backAvailable;
    }
}
