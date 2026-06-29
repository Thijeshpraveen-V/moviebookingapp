package com.example.movieapp.controllers;
import com.example.movieapp.models.Booking;
import com.example.movieapp.utils.JSONUtils;
import com.example.movieapp.utils.Session;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.util.Objects;
import java.util.List;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Scene;  
import javafx.event.ActionEvent;
import java.io.IOException;


public class PaymentSummaryController {

    @FXML
    private Label usernameLabel;

    @FXML private Label movieLabel;
    @FXML private Label theatreLabel;
    @FXML private Label timeLabel;
    @FXML private Label seatsLabel;
    @FXML private Label priceLabel;
    @FXML private Button confirmButton;

    @FXML
    private Label showTimeLabel;

    @FXML
    private Label amountLabel;

    @FXML
    public void initialize() {
        String username = Session.getLoggedInUser();
        String theatre = Session.getSelectedTheatre();
        String movie = Session.getSelectedMovie();

        Booking latestBooking = null;

        // Retrieve last booking by user for current theatre and movie
        Booking sessionBooking = Session.getBooking();


        if (sessionBooking != null &&
            sessionBooking.getUsername().equals(username) &&
            sessionBooking.getTheatre().equals(theatre) &&
            sessionBooking.getMovie().equals(movie)) {
            latestBooking = sessionBooking;
        } else {
            // Fallback: Get from all user's bookings
            List<Booking> allBookings = JSONUtils.getUserBookings(username);
            for (int i = allBookings.size() - 1; i >= 0; i--) {
                Booking b = allBookings.get(i);
                if(Objects.equals(b.getTheatre(),theatre) && Objects.equals(b.getMovie(),movie)) {
                    latestBooking = b;
                    break;
                }
            }
        }
        
        if (latestBooking != null) {
            usernameLabel.setText(latestBooking.getUsername());
            theatreLabel.setText(latestBooking.getTheatre());
            movieLabel.setText(latestBooking.getMovie());
            seatsLabel.setText(String.join(", ", latestBooking.getSeats()));
            showTimeLabel.setText(latestBooking.getShowtime());
            amountLabel.setText("₹ " + latestBooking.getTotalAmount());
        } else {
            usernameLabel.setText(username);
            theatreLabel.setText(theatre);
            movieLabel.setText(movie);
            seatsLabel.setText("-");
            showTimeLabel.setText("-");
            amountLabel.setText("-");
        }

        System.out.println("Latest booking: " + latestBooking);
    }

    @FXML
    private void handleFinish(ActionEvent event) {
  
        // For now, redirect to booking history
        try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/booking_history.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
        
        System.out.println("Moved to Booking History.");
    } catch (IOException e) {
        System.err.println("Error loading booking_history.fxml");
        e.printStackTrace();
    }
    }
}
