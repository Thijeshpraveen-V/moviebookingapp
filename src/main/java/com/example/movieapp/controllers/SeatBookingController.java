package com.example.movieapp.controllers;

import com.example.movieapp.models.Booking;
import com.example.movieapp.utils.JSONUtils;
import com.example.movieapp.utils.SceneController;
import com.example.movieapp.utils.Session;
import com.example.movieapp.models.BookingSession;

import javafx.fxml.FXML;

import javafx.scene.layout.GridPane;
import java.util.List;
import java.util.ArrayList;
import javafx.scene.control.*;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class SeatBookingController {

    @FXML private Label movieLabel;
    @FXML private Label theatreLabel;
    @FXML private Label showtimeLabel;
    @FXML private GridPane seatGrid;
    @FXML private Label selectedSeatsLabel;
    @FXML private Label totalAmountLabel;
    @FXML private Button confirmButton;

    private List<String> selectedSeats = new ArrayList<>();
    private final int seatPrice = 150;

    @FXML
    public void initialize() {
        String selectedMovie = Session.getSelectedMovie();
        String selectedTheatre = Session.getSelectedTheatre();
        String selectedShowtime = Session.getSelectedShowtime();
        movieLabel.setText(selectedMovie);
        theatreLabel.setText(selectedTheatre);
        showtimeLabel.setText(selectedShowtime);
        showtimeLabel.setText("Showtime: 7:30 PM");

        generateSeatButtons();
        updateSelectedSeatsDisplay();
    }

    private void generateSeatButtons() {
        char[] rows = {'A', 'B', 'C', 'D'};
        int cols = 8;

        for (int row = 0; row < rows.length; row++) {
            for (int col = 1; col <= cols; col++) {
                String seatId = rows[row] + String.valueOf(col);
                Button seatButton = new Button(seatId);
                seatButton.setStyle("-fx-background-color: lightgray;");
                seatButton.setPrefWidth(50);

                seatButton.setOnAction(e -> toggleSeat(seatButton, seatId));
                seatGrid.add(seatButton, col - 1, row);
            }
        }
    }

    private void toggleSeat(Button button, String seatId) {
        if (selectedSeats.contains(seatId)) {
            selectedSeats.remove(seatId);
            button.setStyle("-fx-background-color: lightgray;");
        } else {
            selectedSeats.add(seatId);
            button.setStyle("-fx-background-color: lightgreen;");
        }
        updateSelectedSeatsDisplay();
    }

    private void updateSelectedSeatsDisplay() {
        selectedSeatsLabel.setText("Selected: " + String.join(", ", selectedSeats));
        int total = selectedSeats.size() * seatPrice;
        totalAmountLabel.setText("Total: ₹ " + total);
        confirmButton.setDisable(selectedSeats.isEmpty());

        if (totalAmountLabel != null) {
            totalAmountLabel.setText("₹" + total);
        } else {
            totalAmountLabel.setText("⚠ totalAmountLabel is null!");
        }

    }



    @FXML
    private void handleConfirm() {
        String username = Session.getLoggedInUser();
        String movie = Session.getSelectedMovie();
        String theatre = Session.getSelectedTheatre();
        
        Session.setSelectedShowtime("7:30 PM"); // For demo purposes, hardcoded showtime
        String showtime = Session.getSelectedShowtime();
        Session.setSelectedSeats(selectedSeats);

        double totalAmount = selectedSeats.size() * seatPrice;

        if (totalAmountLabel != null) {
            totalAmountLabel.setText("₹" + totalAmount);
        } else {
            totalAmountLabel.setText("⚠ totalAmountLabel is null!");

        }
        Booking booking = new Booking(username, movie, theatre, showtime,selectedSeats,  totalAmount);


        

        // Save to in-memory BookingSession
        BookingSession.getInstance().setBooking(booking);

        // Save to bookings.json
        JSONUtils.addBooking(booking);
        Session.setBooking(booking);
        // Navigate to payment summary screen
        SceneController.switchScene("fxml/payment_summary.fxml", confirmButton);
    }

    @FXML
    private void handleBack(ActionEvent event) {
    // Navigate to the previous scene (e.g., theatre selection)
    SceneController.switchScene("fxml/theatre_selection.fxml", (Node) event.getSource());
}

}
