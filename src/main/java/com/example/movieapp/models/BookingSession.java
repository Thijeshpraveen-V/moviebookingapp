package com.example.movieapp.models;

import java.util.List;

public class BookingSession {
    private static BookingSession instance;

    private String username;
    private String movie;
    private String theatre;
    private String showtime;
    private List<String> selectedSeats;
    private double totalAmount;

    private BookingSession() {}

    public static BookingSession getInstance() {
        if (instance == null) {
            instance = new BookingSession();
        }
        return instance;
    }

     public void setBooking(Booking booking) {
        this.username = booking.getUsername();
        this.movie = booking.getMovie();
        this.theatre = booking.getTheatre();
        this.showtime = booking.getShowtime();
        this.selectedSeats = booking.getSeats();
        this.totalAmount = booking.getTotalAmount();
    }

    // Set all booking data at once
    public void getBooking(Booking booking) {
        this.username = booking.getUsername();
        this.movie = booking.getMovie();
        this.theatre = booking.getTheatre();
        this.showtime = booking.getShowtime();
        this.selectedSeats = booking.getSeats();
        this.totalAmount = booking.getTotalAmount();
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

    public List<String> getSelectedSeats() {
        return selectedSeats;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // Optionally: Clear session data
    public void clearSession() {
        username = null;
        movie = null;
        theatre = null;
        showtime = null;
        selectedSeats = null;
        totalAmount = 0.0;
    }
}
