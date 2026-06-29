package com.example.movieapp.controllers;

import com.example.movieapp.models.Booking;
import com.example.movieapp.utils.JSONUtils;
import com.example.movieapp.utils.Session;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class BookingHistoryController {

    @FXML
    private ListView<String> bookingListView;

    @FXML
    public void initialize() {
    String username = Session.getLoggedInUser();
    System.out.println("Loading booking history for user: " + username);
    List<Booking> bookings = JSONUtils.loadBookings();
    System.out.println("Loaded bookings: " + bookings.size());
    ObservableList<String> items = FXCollections.observableArrayList();
    for (Booking b : bookings) {
        System.out.println("Checking booking: " + b.getUsername() + " for user: " + username);
        if (b.getUsername() != null && username != null && b.getUsername().equals(username)) { 
            
            String entry = String.format("%s | %s | %s | Seats: %s | Time: %s | ₹%.2f",
                    b.getTheatre(), b.getMovie(), b.getShowtime(),
                    String.join(", ", b.getSeats()), b.getBookingDate(), b.getTotalAmount());
            items.add(entry);
        
    }
    bookingListView.setItems(items);


}
    }

@FXML
    private void handleBack(ActionEvent event) {
        try {
            System.out.println("Going back to movie_list.fxml...");

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/movie_list.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            System.err.println("Failed to load movie_list.fxml:");
            e.printStackTrace();
        }
    }}
