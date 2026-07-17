package towerDefense.app;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import towerDefense.*;
import java.util.List;
import java.util.Objects;

public class GameMapView {
    private final GameMap gameMap;
    private final TerrainPiece playerBase;
    private final BuildSpots buildSpots;

    private Integer selectedBuildSpot = null;

    public GameMapView(GameMap gameMap, PlayerBase playerBase, BuildSpots buildSpots) {
        this.gameMap = gameMap;
        this.playerBase = new TerrainPiece(playerBase.getPosition());
        this.buildSpots = buildSpots;
    }

    public Integer getAndClearClickedSpot() {
        Integer index = selectedBuildSpot;
        selectedBuildSpot = null;
        return index;
    }

    public void render(Pane pane) {
        renderTerrain(pane);
        renderBuildSpots(pane);
        Image playerBaseImg = openImage("/Terrains/PlayerBase.png");
        addTerrain(playerBase, playerBaseImg, 0, pane.getChildren());
    }

    private void renderTerrain(Pane pane) {
        Image terrain = openImage("/Terrains/Terrain.png");
        Image corner = openImage("/Terrains/Corner.png");
        Image path = openImage("/Terrains/Path.png");
        ObservableList<Node> children = pane.getChildren();
        addTerrain(gameMap.getTerrain(), terrain, 0, children);
        addTerrain(gameMap.getDrPath(), corner, 90, children);
        addTerrain(gameMap.getDlPath(), corner, 270, children);
        addTerrain(gameMap.getUrPath(), corner, 180, children);
        addTerrain(gameMap.getUlPath(), corner, 0, children);
        addTerrain(gameMap.getvPath(), path, 0, children);
        addTerrain(gameMap.gethPath(), path, 90, children);
    }

    private void renderBuildSpots(Pane pane) {
        Image buildSpotImage = openImage("/Terrains/BuildSpot.png");
        List<BuildSpot> buildSpotList = buildSpots.getBuildSpots();
        for (int i = 0; i < buildSpotList.size(); i++) {
            final int index = i;
            BuildSpot buildSpot = buildSpotList.get(i);
            ImageView buildSpotView = new ImageView(buildSpotImage);
            buildSpotView.setX(buildSpot.getPosition().getX() - buildSpot.getWidth() / 2);
            buildSpotView.setY(buildSpot.getPosition().getY() - buildSpot.getHeight() / 2);
            buildSpotView.setPickOnBounds(true);
            buildSpotView.setOnMouseClicked((event) -> {
                selectedBuildSpot = index;
            });
            pane.getChildren().add(buildSpotView);
        }
    }

    private Image openImage(String path) {
        return new Image(Objects.requireNonNull(getClass().getResourceAsStream(path)));
    }

    private void addTerrain(List<TerrainPiece> ArrayTerrain, Image imageType, double rotation, ObservableList<Node> children) {
        for (TerrainPiece terrain : ArrayTerrain) {
            addTerrain(terrain, imageType, rotation, children);
        }
    }

    private void addTerrain(TerrainPiece terrain, Image imageType, double rotation, ObservableList<Node> children) {
        ImageView terrainView = new ImageView(imageType);
        terrainView.setFitWidth(100);
        terrainView.setFitHeight(100);
        terrainView.setX(terrain.getPosition().getX() - 50);
        terrainView.setY(terrain.getPosition().getY() - 50);
        if (rotation != 0) {
            terrainView.setRotate(rotation);
        }
        children.add(terrainView);
    }
}