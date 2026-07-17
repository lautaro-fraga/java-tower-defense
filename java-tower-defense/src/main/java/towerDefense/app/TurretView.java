package towerDefense.app;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import towerDefense.Turret;
import towerDefense.TurretType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class TurretView {
    private List<Turret> turrets;
    private final Map<TurretType, Image> sprites = new HashMap<>();
    private final Map<TurretType, Image> gifs = new HashMap<>();

    public TurretView(List<Turret> turrets) {
        this.turrets = turrets;
        sprites.put(TurretType.SIMPLE, openImage("/Turrets/SimpleTurret.png"));
        sprites.put(TurretType.FAST, openImage("/Turrets/FastTurret.png"));
        sprites.put(TurretType.POWERFUL, openImage("/Turrets/PowerfulTurret.png"));
        gifs.put(TurretType.SIMPLE, openImage("/Turrets/SimpleTurret.gif"));
        gifs.put(TurretType.FAST, openImage("/Turrets/FastTurret.gif"));
        gifs.put(TurretType.POWERFUL, openImage("/Turrets/PowerfulTurret.gif"));
    }

    public void setTurrets(List<Turret> turrets) {
        this.turrets = turrets;
    }

    public void render(Pane pane) {
        if (turrets == null) return;
        ObservableList<Node> children = pane.getChildren();
        for (Turret t : turrets) {
            Image turretImage;
            if (t.isAiming()) {
                turretImage = gifs.get(t.getType());
            } else {
                turretImage = sprites.get(t.getType());
            }
            ImageView turretView = new ImageView(turretImage);
            turretView.setX(t.getPosition().getX() - t.getWidth()/2);
            turretView.setY(t.getPosition().getY() - t.getHeight()/2);
            turretView.setFitHeight(t.getHeight());
            turretView.setFitWidth(t.getWidth());
            turretView.setRotate(t.getAimedDirection());
            children.add(turretView);
        }
    }

    private Image openImage(String path) {
        return new Image(Objects.requireNonNull(getClass().getResourceAsStream(path)));
    }
}