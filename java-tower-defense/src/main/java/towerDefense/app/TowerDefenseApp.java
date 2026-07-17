package towerDefense.app;

import javafx.application.Application;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import org.xml.sax.SAXException;
import towerDefense.TowerDefense;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;


public class TowerDefenseApp extends Application {

    static void main(String[] args) {
        Application.launch();
    }

    @Override
    public void start(Stage stage) throws ParserConfigurationException, IOException, SAXException {
        var td = new TowerDefense();
        var view = new TowerDefenseView(stage, td);
        var controller = new TowerDefenseController(td, view);
        playBackgroundMusic();
    }

    private void playBackgroundMusic() {
        var resource = getClass().getResource("/Sounds/GAME_MUSIC.mp3");
        if (resource != null) {
            Media media = new Media(resource.toExternalForm());
            MediaPlayer backgroundMusic = new MediaPlayer(media);
            backgroundMusic.setCycleCount(MediaPlayer.INDEFINITE);
            backgroundMusic.setVolume(0.3);
            backgroundMusic.play();
        }
    }

}

