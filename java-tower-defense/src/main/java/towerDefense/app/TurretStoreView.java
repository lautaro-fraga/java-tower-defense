package towerDefense.app;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import towerDefense.GameState;
import towerDefense.TurretType;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class TurretStoreView {
    private TurretType selectedTurretType = null;
    private Text moneyText;
    private Text pointsText;
    private int lastXPosition = 20;
    private final Map<TurretType, Image> turretSprites = new HashMap<>();

    public TurretStoreView() {
        turretMapInitialize();
    }

    public TurretType getAndClearSelectedTurret() {
        TurretType type = selectedTurretType;
        selectedTurretType = null;
        return type;
    }

    public void loadTurretStoreView(Pane pane) {
        lastXPosition = 20;

        Rectangle rectangle = new Rectangle(800, 100);
        rectangle.setY(500);
        rectangle.setFill(Color.BLACK);

        moneyText = new Text("Money: 0");
        moneyText.setX(450);
        moneyText.setY(540);
        moneyText.setFill(Color.GOLD);

        pointsText = new Text("Points: 0");
        pointsText.setX(450);
        pointsText.setY(570);
        pointsText.setFill(Color.WHITE);

        pane.getChildren().addAll(rectangle, moneyText, pointsText);
    }

    public void update(GameState state) {
        if (moneyText != null) moneyText.setText("Money: " + state.getCurrency());
        if (pointsText != null) pointsText.setText("Points: " + state.getPoints());
    }

    public void loadTurret(Pane pane, int turretCost, TurretType type) {
        ImageView turretBuyView = new ImageView(turretSprites.get(type));
        turretBuyView.setFitWidth(70);
        turretBuyView.setFitHeight(70);
        turretBuyView.setX(lastXPosition);
        turretBuyView.setY(510);
        turretBuyView.setPickOnBounds(true);

        turretBuyView.setOnMouseClicked(e -> {
            selectedTurretType = type;
        });

        Text turretCostText = new Text("$" + turretCost);
        turretCostText.setFill(Color.GOLD);
        turretCostText.setX(lastXPosition + 20);
        turretCostText.setY(590);

        lastXPosition += 100;
        pane.getChildren().addAll(turretBuyView, turretCostText);
    }

    private void turretMapInitialize() {
        turretSprites.put(TurretType.FAST, new Image(Objects.requireNonNull(getClass().getResourceAsStream("/Turrets/FastTurret.png"))));
        turretSprites.put(TurretType.SIMPLE, new Image(Objects.requireNonNull(getClass().getResourceAsStream("/Turrets/SimpleTurret.png"))));
        turretSprites.put(TurretType.POWERFUL, new Image(Objects.requireNonNull(getClass().getResourceAsStream("/Turrets/PowerfulTurret.png"))));
    }
}