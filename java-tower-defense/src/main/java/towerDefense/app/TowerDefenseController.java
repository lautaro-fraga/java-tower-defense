package towerDefense.app;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import towerDefense.*;

import java.util.ArrayList;
import java.util.List;

public class TowerDefenseController {
    private final TowerDefense model;
    private final TowerDefenseView view;
    private final AnimationTimer loop;
    private final SoundEffects soundEffects;

    private int currentLevel = 0;
    private Event eventState = null;
    private boolean resetRequired = false;

    public TowerDefenseController(TowerDefense model, TowerDefenseView view) {
        this.model = model;
        this.view = view;
        this.soundEffects = new SoundEffects();

        this.loop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                runTick();
            }
        };

        setupNavigation();
    }

    private void runTick() {
        List<Action> actions = new ArrayList<>();

        TurretType selected = view.getTurretStoreView().getAndClearSelectedTurret();
        if (selected != null) actions.add(new ActionPlaceTurret(selected));

        Integer spotIndex = view.getGameMapView().getAndClearClickedSpot();
        if (spotIndex != null) actions.add(new ActionSelectBuildSpot(spotIndex));

        processEvents(model.update(actions));
        view.render(model.getGameState());
    }

    private void processEvents(List<Event> events) {
        for (Event event : events) {
            soundEffects.play(event);

            if (event == Event.WIN) {
                handleLevelWin();
            } else if (event == Event.LOSE) {
                handleGameOver();
            }
        }
    }

    private void handleLevelWin() {
        loop.stop();
        if (currentLevel >= model.getTotalLevels()) {
            eventState = Event.DEFINITIVE_WIN;
            view.getMenuView().gameWon();
            soundEffects.play(Event.DEFINITIVE_WIN);
        } else {
            eventState = Event.WIN;
            view.getMenuView().levelTransition(currentLevel);
        }
        view.showMenu();
    }

    private void handleGameOver() {
        eventState = Event.LOSE;
        loop.stop();
        view.getMenuView().gameLost();
        view.showMenu();
    }

    private void setupNavigation() {
        this.view.getMenuView().setButtonActions(() -> {
            try {
                if (resetRequired || eventState == Event.DEFINITIVE_WIN || eventState == Event.LOSE) {
                    resetGame();
                } else {
                    advanceLevel();
                }
            } catch (Exception e) {
                showError(e.getMessage());
            }
        });
    }

    private void advanceLevel() throws Exception {
        model.loadNextLevel();
        currentLevel++;
        eventState = null;
        view.showGame(model.getGameState());
        loadStoreUI();
        loop.start();
    }

    private void resetGame() {
        model.reset();
        currentLevel = 0;
        eventState = null;
        resetRequired = false;
        view.getMenuView().startView();
    }

    private void loadStoreUI() {
        for (TurretType type : TurretType.values()) {
            view.addTurretStore(TurretFactory.getCost(type), type);
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
        Platform.exit();
    }
}