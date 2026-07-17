package towerDefense;

public class TerrainPiece {
    private final double width = 100;
    private final double height = 100;
    private final Vec2D position;

    public TerrainPiece(Vec2D position) {
        this.position = position;
    }

    public Vec2D getPosition() {
        return position;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }
}