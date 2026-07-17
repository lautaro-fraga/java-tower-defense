package towerDefense;


public class BuildSpot {
    private final Vec2D position;
    private Turret turret;
    private final double width = 100;
    private final double height= 100;

    public BuildSpot(Vec2D position){
        this.position = position;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public void placeTurret(Turret turret) {
        this.turret = turret;
    }

    public Turret getTurret() {
        return turret;
    }

    public Vec2D getPosition() {
        return position;
    }
}
