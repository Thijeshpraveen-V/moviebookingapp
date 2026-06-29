package com.example.movieapp.models;

import java.util.List;

public class Booking {
    private String username;
    private String movie;
    private String theatre;
    private String showtime;
    private List<String> seats;
    private double totalAmount;
    private String bookingDate; 
    public Booking() {
        // Default constructor required for Jackson
    }

    public Booking(String username, String movie, String theatre, String showtime, List<String> seats, double totalAmount) {
        this.username = username;
        this.movie = movie;
        this.theatre = theatre;
        this.showtime = showtime;
        this.seats = seats;
        this.totalAmount = totalAmount;
    }

    
    // Getters
    public String getUsername() {
        return username;
    }

    public String getMovie() {
        return movie;
    }

    public String getTheatre() {
        return theatre;
    }

    public String getShowtime() {
        return showtime;
    }

    public List<String> getSeats() {
        return seats;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    public String getBookingDate() {
        return bookingDate;
    }

    // Setters (optional, needed by Jackson)
    public void setUsername(String username) {
        this.username = username;
    }

    public void setMovie(String movie) {
        this.movie = movie;
    }

    public void setTheatre(String theatre) {
        this.theatre = theatre;
    }

    public void setShowtime(String showtime) {
        this.showtime = showtime;
    }

    public void setSeats(List<String> seats) {
        this.seats = seats;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }
}
