package Show.Pluzo.com.DTO;

import java.util.List;

public class MovieDTO {

    private String title;
    private String description;
    private String director;
    private String genre;
    private String releaseDate;
    private int year;
    private int duration;
    private String posterUrl;

    private List<String> languages;
    private List<String> showTimes;

    private double frontSeatPrice;
    private double middleSeatPrice;
    private double backSeatPrice;
    private double price;

    private int frontSeatLimit;
    private int middleSeatLimit;
    private int backSeatLimit;

    // ✅ Removed: private List<Long> theaterIds;

    // ==== Getters and Setters ====

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getReleaseDate() { return releaseDate; }
    public void setReleaseDate(String releaseDate) { this.releaseDate = releaseDate; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }

    public List<String> getLanguages() { return languages; }
    public void setLanguages(List<String> languages) { this.languages = languages; }

    public List<String> getShowTimes() { return showTimes; }
    public void setShowTimes(List<String> showTimes) { this.showTimes = showTimes; }

    public double getFrontSeatPrice() { return frontSeatPrice; }
    public void setFrontSeatPrice(double frontSeatPrice) { this.frontSeatPrice = frontSeatPrice; }

    public double getMiddleSeatPrice() { return middleSeatPrice; }
    public void setMiddleSeatPrice(double middleSeatPrice) { this.middleSeatPrice = middleSeatPrice; }

    public double getBackSeatPrice() { return backSeatPrice; }
    public void setBackSeatPrice(double backSeatPrice) { this.backSeatPrice = backSeatPrice; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getFrontSeatLimit() { return frontSeatLimit; }
    public void setFrontSeatLimit(int frontSeatLimit) { this.frontSeatLimit = frontSeatLimit; }

    public int getMiddleSeatLimit() { return middleSeatLimit; }
    public void setMiddleSeatLimit(int middleSeatLimit) { this.middleSeatLimit = middleSeatLimit; }

    public int getBackSeatLimit() { return backSeatLimit; }
    public void setBackSeatLimit(int backSeatLimit) { this.backSeatLimit = backSeatLimit; }

    // ❌ Removed this method
    // public List<Long> getTheaterIds() { return theaterIds; }
    // public void setTheaterIds(List<Long> theaterIds) { this.theaterIds = theaterIds; }
}
