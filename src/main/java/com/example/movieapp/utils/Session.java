package com.example.movieapp.utils;

import java.util.List;

import com.example.movieapp.models.Booking;

public class Session {
    private static String loggedInUser;
    private static String selectedMovie;
    private static String selectedTheatre;
    private static String selectedShowtime;
    private static List<String> selectedSeats;
    private static double totalAmount;

    public static void setLoggedInUser(String user) {
        loggedInUser = user;
    }

    public static String getLoggedInUser() {
        return loggedInUser;
    }

    public static void setSelectedMovie(String movie) {
        selectedMovie = movie;
    }

    public static String getSelectedMovie() {
        return selectedMovie;
    }

    public static void setSelectedTheatre(String theatre) {
        selectedTheatre = theatre;
    }

    public static String getSelectedTheatre() {
        return selectedTheatre;
    }

    public static void setSelectedShowtime(String showtime) {
        selectedShowtime = showtime;
    }

    public static String getSelectedShowtime() {
        return selectedShowtime;
    }

    public static void setSelectedSeats(List<String> seats) {
        selectedSeats = seats;
    }

    public static List<String> getSelectedSeats() {
        return selectedSeats;
    }

    public static void setTotalAmount(double amount) {
        totalAmount = amount;
    }

    public static double getTotalAmount() {
        return totalAmount;
    }

    public static void clearSession() {
        loggedInUser = null;
        selectedMovie = null;
        selectedTheatre = null;
        selectedShowtime = null;
        selectedSeats = null;
        totalAmount = 0.0;
    }

    private static Booking booking;

    public static void setBooking(Booking b) {
        booking = b;
    }

    public static Booking getBooking() {
        return booking;
    }
}
