package towerDefense.app;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import towerDefense.TowerDefense;

import java.util.Objects;

public class MenuView {
    private final Image title;
    private final ImageView titleView;
    private final Button playButton;
    private Runnable buttonActions;
    private final Button exitButton;
    private final Text text;
    private final StackPane stackPane;

    MenuView(TowerDefense towerDefense) {
        this.title = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/gameTitle.png")));
        this.titleView = new ImageView(title);
        this.titleView.setTranslateY(-25);
        this.playButton = new Button("Play");
        this.playButton.setTranslateY(100);
        this.playButton.setOnAction(e -> {
            if (buttonActions != null) buttonActions.run();
        });
        this.text = new Text("");
        this.exitButton = new Button("Exit");
        this.exitButton.setTranslateY(150);
        this.exitButton.setOnAction(e -> Platform.exit());
        this.text.fontProperty().setValue(Font.font("Courier New", FontWeight.BOLD, 36));
        this.text.setTranslateY(40);
        this.stackPane = new StackPane(titleView, playButton, exitButton, text);
        this.stackPane.setBackground(new Background(new BackgroundFill(Color.CORNFLOWERBLUE, null, null)));
    }

    public void setButtonActions(Runnable buttonActions) {
        this.buttonActions = buttonActions;
    }

    public void startView() {
        changeText("");
        changePlayButtonText("Play");
    }

    public void levelTransition(int level) {
        changeText("YOU COMPLETED THE LEVEL " + level);
        changePlayButtonText("Next Level");
    }

    public void gameLost() {
        changeText("YOU LOST!");
        changePlayButtonText("Back to menu");
    }

    public void gameWon() {
        changeText("YOU WON!");
        changePlayButtonText("Back to Menu");
    }

    public StackPane getMenuViewPane() {
        return stackPane;
    }

    private void changeText(String newText) {
        text.textProperty().setValue(newText);
    }

    private void changePlayButtonText(String newText) {
        playButton.textProperty().setValue(newText);
    }

}
