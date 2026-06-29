package com.example.movieapp.controllers;

import com.example.movieapp.models.Movie;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MovieCell extends ListCell<Movie> {

    private HBox content;
    private ImageView posterView;
    private VBox info;
    private Label title;
    private Label genre;

    public MovieCell() {
        super();

        posterView = new ImageView();
        posterView.setFitHeight(80);
        posterView.setFitWidth(60);
        posterView.setPreserveRatio(true);

        title = new Label();
        title.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");

        genre = new Label();
        genre.setStyle("-fx-text-fill: gray;");

        info = new VBox(title, genre);
        info.setAlignment(Pos.CENTER_LEFT);
        info.setSpacing(5);

        content = new HBox(posterView, info);
        content.setSpacing(15);
        content.setAlignment(Pos.CENTER_LEFT);
    }

    @Override
    protected void updateItem(Movie movie, boolean empty) {
        super.updateItem(movie, empty);
        if (empty || movie == null) {
            setGraphic(null);
        } else {
            // Load image from resources
            String posterPath = movie.getPoster();
            if (posterPath != null && !posterPath.isEmpty()) {
                try {
                    Image img = new Image(getClass().getResourceAsStream(posterPath));
                    posterView.setImage(img);
                } catch (Exception e) {
                    posterView.setImage(null);
                }
            } else {
                posterView.setImage(null);
            }

            title.setText(movie.getTitle());
            genre.setText(movie.getGenre());

            setGraphic(content);
        }
    }
}
