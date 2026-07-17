package towerDefense.app;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import towerDefense.GameState;
import towerDefense.TowerDefense;
import towerDefense.TurretType;

public class TowerDefenseView {
    private final Stage stage;
    private final Scene mainScene;
    private final MenuView menuView;
    private final Pane mapPane;
    private final Pane entityPane;
    private GameMapView gameMapView;
    private EnemyView enemyView;
    private TurretView turretView;
    private final TurretStoreView turretStoreView;

    public TowerDefenseView(Stage stage, TowerDefense td) {
        this.stage = stage;
        this.menuView = new MenuView(td);
        this.turretStoreView = new TurretStoreView();
        this.mapPane = new Pane();
        this.entityPane = new Pane();
        this.entityPane.setMouseTransparent(true);
        this.mainScene = new Scene(menuView.getMenuViewPane(), 800, 600);
        stage.setScene(mainScene);
        stage.show();
    }

    public void showGame(GameState state) {
        this.gameMapView = new GameMapView(state.getGameMap(), state.getPlayerBase(), state.getBuildSpots());
        this.enemyView = new EnemyView(state.getEnemies());
        this.turretView = new TurretView(state.getBuildSpots().getTurrets());
        mapPane.getChildren().clear();
        gameMapView.render(mapPane);
        turretStoreView.loadTurretStoreView(mapPane);
        mapPane.getChildren().add(entityPane);
        mainScene.setRoot(mapPane);
    }

    public void showMenu() {
        mainScene.setRoot(menuView.getMenuViewPane());
    }

    public void render(GameState state) {
        entityPane.getChildren().clear();
        if (enemyView != null) enemyView.render(entityPane);
        if (turretView != null) {
            turretView.setTurrets(state.getBuildSpots().getTurrets());
            turretView.render(entityPane);
        }
        turretStoreView.update(state);
    }

    public MenuView getMenuView() {
        return menuView;
    }

    public TurretStoreView getTurretStoreView() {
        return turretStoreView;
    }

    public GameMapView getGameMapView() {
        return gameMapView;
    }

    public void addTurretStore(int cost, TurretType type) {
        turretStoreView.loadTurret(mapPane, cost, type);
    }
}