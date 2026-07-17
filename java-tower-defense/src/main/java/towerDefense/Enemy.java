package towerDefense;

import java.util.List;

public class Enemy {
    private final EnemyStats baseStats;
    private Vec2D position;
    private int currentHealth;
    private int currentPathIndex;
    private boolean dead;
    private Vec2D actualDirection;

    public Enemy(EnemyStats baseStats, Vec2D startPos) {
        this.baseStats = baseStats;
        reset(startPos);
    }

    public EnemyType getType() {
        return this.baseStats.type();
    }

    public double getHeight() {
        return this.baseStats.height();
    }

    public double getWidth() {
        return this.baseStats.width();
    }

    public Vec2D getPosition() {
        return this.position;
    }

    public int getHp() {
        return this.baseStats.hp();
    }

    public int getCurrentHealth() {
        return this.currentHealth;
    }

    public double getAngleDirection() {
        return Math.toDegrees(Math.atan2(this.actualDirection.getY(), this.actualDirection.getX()));
    }

    public int getCurrentPathIndex() {
        return this.currentPathIndex;
    }

    public int getDamage() {
        return this.baseStats.damage();
    }

    public int getLoot() {
        return this.baseStats.loot();
    }

    public int getPoints() {
        return this.baseStats.points();
    }

    public Event update(List<Vec2D> path) {
        if (this.dead) return null;

        if (this.currentHealth <= 0) {
            this.dead = true;
            return Event.ENEMY_DEATH;
        }

        if (currentPathIndex >= path.size()) {
            this.dead = true;
            return Event.ENEMY_HIT;
        }

        move(path);
        return null;
    }

    public void reset(Vec2D startPos) {
        this.position = startPos.copy();
        this.currentHealth = this.baseStats.hp();
        this.currentPathIndex = 0;
        this.dead = false;
        this.actualDirection = new Vec2D(0, 0);
    }

    private void move(List<Vec2D> path) {
        double distanceToTravel = this.baseStats.speed() * TowerDefense.DT;

        while (distanceToTravel > 0 && hasNotReachedEnd(path)) {
            Vec2D targetNode = path.get(currentPathIndex);
            double distToNode = this.position.distanceTo(targetNode);

            if (canReachNode(distToNode, distanceToTravel)) {
                distanceToTravel -= consumeDistanceToNode(targetNode);
            } else {
                moveTowards(targetNode, distanceToTravel);
                distanceToTravel = 0;
            }
        }
    }

    private boolean hasNotReachedEnd(List<Vec2D> path) {
        return currentPathIndex < path.size();
    }

    private boolean canReachNode(double distanceNeeded, double distanceAvailable) {
        return distanceNeeded <= distanceAvailable;
    }

    private double consumeDistanceToNode(Vec2D targetNode) {
        double distanceConsumed = this.position.distanceTo(targetNode);
        this.position.set(targetNode.getX(), targetNode.getY());
        currentPathIndex++;
        return distanceConsumed;
    }

    private void moveTowards(Vec2D target, double distance) {
        Vec2D direction = calculateDirection(target);
        this.actualDirection = direction;

        Vec2D movement = direction.copy();
        movement.multiply(distance);
        this.position.add(movement);
    }

    private Vec2D calculateDirection(Vec2D target) {
        Vec2D dir = target.copy();
        dir.subtract(this.position);
        dir.normalize();
        return dir;
    }

    public void takeDamage(int amount) {
        this.currentHealth = Math.max(this.currentHealth - amount, 0);
    }

    public boolean isDead() {
        return this.dead;
    }

    // For testing
    public void setPosition(Vec2D vec2D) {
        this.position = vec2D.copy();
    }

    public double getDistanceTo(Vec2D position) {
        return this.position.distanceTo(position);
    }
}