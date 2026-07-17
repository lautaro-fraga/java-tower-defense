package towerDefense;

public class Projectile {
    private final double HEIGHT = 1;
    private final double WIDTH = 1;
    private final Vec2D position;
    private Enemy target;
    private int damage;
    private double speed;
    private boolean active = true;

    public Projectile(Vec2D startPos, Enemy target, int damage, double speed) {
        this.position = startPos.copy();
        reset(startPos, target, damage, speed);
    }

    public Vec2D getPosition() {
        return this.position.copy();
    }

    public Enemy getTarget() {
        return this.target;
    }

    private boolean checkCollision() {
        double pMinX = position.getX() - WIDTH / 2;
        double pMaxX = position.getX() + WIDTH / 2;
        double pMinY = position.getY() - HEIGHT / 2;
        double pMaxY = position.getY() + HEIGHT / 2;
        double eMinX = target.getPosition().getX() - target.getWidth() / 2;
        double eMaxX = target.getPosition().getX() + target.getWidth() / 2;
        double eMinY = target.getPosition().getY() - target.getHeight() / 2;
        double eMaxY = target.getPosition().getY() + target.getHeight() / 2;
        return pMinX < eMaxX && pMaxX > eMinX && pMinY < eMaxY && pMaxY > eMinY;
    }

    public void update(double dt) {
        if (!active) return;
        if (target.isDead()) {
            active = false;
            return;
        }
        Vec2D targetPos = target.getPosition();
        Vec2D direction = targetPos.copy();
        direction.subtract(this.position);
        double distanceToTarget = direction.length();
        double moveDistance = this.speed * dt;
        if (distanceToTarget <= moveDistance) {
            this.position.set(targetPos.getX(), targetPos.getY());
        } else {
            direction.normalize();
            direction.multiply(moveDistance);
            this.position.add(direction);
        }
        if (checkCollision()) {
            target.takeDamage(damage);
            active = false;
        }
    }

    public void reset(Vec2D startPos, Enemy target, int damage, double speed) {
        this.position.set(startPos.getX(), startPos.getY());
        this.target = target;
        this.damage = damage;
        this.speed = speed;
        this.active = true;
    }

    public boolean isActive() {
        return this.active;
    }
}