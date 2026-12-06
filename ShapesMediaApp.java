import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import javafx.scene.control.*;

import javafx.scene.effect.Glow;

import javafx.scene.layout.VBox;

public class ShapesMediaApp extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override 
    public void start(Stage stage){
        Glow glowEffect = new Glow(0.5);

        MediaPlayer mediaPlayer = new MediaPlayer(new Media("path/to/media/sample.wav")); // Replace with your media file path

        Slider sizeSlider = new Slider(1, 50, 100);
        sizeSlider.setShowTickLabels(true);

        Button playButton = new Button("Play");
        playButton.setOnAction(e -> {
            String mediaFilePath = "path/to/media/sample.wav";
            playMedia(mediaFilePath);
        });
        Button pauseButton = new Button("Pause");
        pauseButton.setOnAction(e -> {
            mediaPlayer.pause();
        });
        Button stopButton = new Button("Stop");
        stopButton.setOnAction(e -> {
            mediaPlayer.stop();
        });

        Circle newCircle = new Circle(100, 100, 50);
        newCircle.setFill(Color.BLUE);
        newCircle.setEffect(glowEffect);

        Rectangle newRectangle = new Rectangle(200, 50, 100, 100);
        newRectangle.setFill(Color.RED);
        newRectangle.setEffect(glowEffect);

        Polygon newPolygon = new Polygon(300, 150, 350, 50, 400, 150);
        newPolygon.setFill(Color.GREEN);
        newPolygon.setEffect(glowEffect);

        Pane shapes= new Pane(newCircle, newRectangle, newPolygon);
        VBox box = new VBox(10, sizeSlider, playButton, pauseButton, stopButton, shapes);
        Scene scene = new Scene(box, 800, 600);
        stage.setTitle("Shapes Media App");
        stage.setScene(scene);
        stage.show();
    }

    public void playMedia(String mediaFilePath) {
        Media media = new Media(mediaFilePath);
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        mediaPlayer.play();
    }

}
