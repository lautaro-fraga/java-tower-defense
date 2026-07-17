package towerDefense;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProjectileTest {

    @Test
    void testProjectileMovementAndCollision() {
        Enemy target = EnemyFactory.createEnemy(EnemyType.HEAVY, new Vec2D(10, 0));
        Projectile p = new Projectile(new Vec2D(0, 0), target, 1, 100.0);

        for (int i = 0; i < 100; i++) {
            p.update(TowerDefense.DT);

        }

        assertEquals(1, target.getHp() - target.getCurrentHealth());
    }

    @Test
    void testProjectileDeactivatesIfTargetDies() {
        Enemy target = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(10, 10));
        Projectile p = new Projectile(new Vec2D(0, 0), target, 10, 400.0);

        target.takeDamage(target.getHp());
        target.update(List.of(new Vec2D(10, 10)));

        p.update(TowerDefense.DT);
        assertFalse(p.isActive());
    }

    @Test
    void testProjectileSpeedIsCorrect() {
        double speed = 50.0;
        Enemy target = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(100, 0));
        Projectile p = new Projectile(new Vec2D(0, 0), target, 10, speed);

        p.update(TowerDefense.DT);

        double expectedX = speed * TowerDefense.DT;
        assertEquals(expectedX, p.getPosition().getX(), 0.001);
    }

    @Test
    void testProjectileImpactsEvenWhenOvershooting() {
        Enemy target = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(100, 0));
        double insaneSpeed = 10000.0;
        Projectile p = new Projectile(new Vec2D(0, 0), target, 10, insaneSpeed);

        p.update(TowerDefense.DT);

        assertEquals(10, target.getHp() - target.getCurrentHealth());
        assertEquals(target.getPosition().getX(), p.getPosition().getX(), 0.001);
    }

    @Test
    void testProjectileImpactsExactlyOnTarget() {
        double distance = 10.0;
        double perfectSpeed = distance / TowerDefense.DT;

        Enemy target = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(distance, 0));
        Projectile p = new Projectile(new Vec2D(0, 0), target, 10, perfectSpeed);

        p.update(TowerDefense.DT);

        assertEquals(10, target.getHp() - target.getCurrentHealth());
        assertEquals(distance, p.getPosition().getX(), 0.001);
    }

    @Test
    void testProjectileHomingBehavior() {
        Enemy target = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(1000, 0));
        Projectile p = new Projectile(new Vec2D(0, 0), target, 10, 50.0);

        p.update(TowerDefense.DT);
        double y1 = p.getPosition().getY();

        assertEquals(0, y1, 0.001);

        target.setPosition(new Vec2D(1500, 1000));

        p.update(TowerDefense.DT);
        double y2 = p.getPosition().getY();

        assertTrue(p.isActive());
        assertTrue(y2 > y1);
        assertTrue(p.getPosition().getX() > 0);
    }

}