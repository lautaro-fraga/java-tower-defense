package towerDefense;

import java.util.List;

public class Turret {
    private final TurretStats baseStats;
    private double cooldown;
    private Enemy enemyFocused;
    private final Vec2D position;

    public Turret(TurretStats baseStats, Vec2D position) {
        this.baseStats = baseStats;
        this.position = position;
    }

    // For testing
    public int getMaxRange() {
        return this.baseStats.maxRange();
    }

    public Enemy getEnemyFocused() {
        return this.enemyFocused;
    }

    public double getFireRate() {
        return this.baseStats.fireRate();
    }

    public Vec2D getPosition() {
        return position;
    }

    public TurretType getType() {
        return this.baseStats.type();
    }

    public double getWidth() {
        return this.baseStats.width();
    }

    public double getHeight() {
        return this.baseStats.height();
    }

    public double getAimedDirection() {
        if (enemyFocused == null) {
            return 0;
        }
        Vec2D enemyDirection = enemyFocused.getPosition().copy();
        enemyDirection.subtract(position.copy());
        enemyDirection.normalize();
        return Math.toDegrees(Math.atan2(enemyDirection.getY(), enemyDirection.getX()));
    }

    public boolean isAiming() {
        return enemyFocused != null;
    }

    public Event update(List<Projectile> projectiles, List<Enemy> enemies) {
        cooldown -= TowerDefense.DT;
        if (cooldown > 0) return null;

        Projectile newProjectile = shootLeadingEnemy(enemies);
        if (newProjectile != null) {
            cooldown = 1.0 / Math.max(1, this.baseStats.fireRate());
            projectiles.add(newProjectile);
            return Event.SHOOT;
        }
        return null;
    }

    private Projectile shootLeadingEnemy(List<Enemy> enemies) {
        if (isAiming()) {
            if (enemyFocused.isDead() || isOutOfRange(enemyFocused)) {
                enemyFocused = null;
            }
        }

        if (enemyFocused == null) {
            int maxPathIndex = -1;
            Enemy leadingEnemy = null;

            for (Enemy e : enemies) {
                if (e.isDead() || isOutOfRange(e)) {
                    continue;
                }
                if (e.getCurrentPathIndex() > maxPathIndex) {
                    maxPathIndex = e.getCurrentPathIndex();
                    leadingEnemy = e;
                }
            }
            this.enemyFocused = leadingEnemy;
        }
        if (isAiming()) {
            return ProjectileFactory.acquire(this.position, this.enemyFocused, this.baseStats.damage(), 400.0);
        }
        return null;
    }

    private boolean isOutOfRange(Enemy en) {
        return en.getDistanceTo(this.position) > this.baseStats.maxRange();
    }
}










