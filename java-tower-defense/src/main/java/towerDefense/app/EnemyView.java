package towerDefense.app;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import towerDefense.Enemy;
import towerDefense.EnemyType;
import towerDefense.Vec2D;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class EnemyView {
    private final Map<EnemyType, Image> sprites = new HashMap<>();

    private final List<Enemy> enemiesAlive;

    public EnemyView(List<Enemy> enemiesAlive) {
        this.enemiesAlive = enemiesAlive;
        sprites.put(EnemyType.SIMPLE, openImage("/Enemys/Tank.gif"));
        sprites.put(EnemyType.HEAVY, openImage("/Enemys/Bunker.gif"));
        sprites.put(EnemyType.STRONG, openImage("/Enemys/StrongTank.gif"));
    }

    public void render(Pane pane) {
        ObservableList<Node> children = pane.getChildren();
        for (Enemy enemy : enemiesAlive) {
            Vec2D pos = enemy.getPosition();
            ImageView enemyImage = new ImageView(sprites.get(enemy.getType()));
            enemyImage.setY(pos.getY() - enemy.getHeight()/2);
            enemyImage.setX(pos.getX() - enemy.getWidth()/2);
            enemyImage.setFitWidth(enemy.getWidth());
            enemyImage.setFitHeight(enemy.getHeight());
            enemyImage.setRotate(enemy.getAngleDirection());
            children.add(enemyImage);
        }
    }

    private Image openImage(String path) {
        return new Image(Objects.requireNonNull(getClass().getResourceAsStream(path)));
    }
}