package towerDefense;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TurretTest {

    @Test
    void testTurretShootsLeadingEnemy() {
        Turret turret = TurretFactory.createTurret(TurretType.SIMPLE, new Vec2D(0, 0));
        double range = turret.getMaxRange();
        Enemy e1 = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(range - 10, 0));
        Enemy e2 = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(range - 10, 0));

        e1.update(List.of(new Vec2D(range - 10, 0), new Vec2D(range + 50, 0)));

        List<Projectile> projectiles = new ArrayList<>();
        turret.update(projectiles, List.of(e1, e2));

        assertEquals(1, projectiles.size());
        assertEquals(e1, projectiles.getFirst().getTarget());
        assertEquals(e1, turret.getEnemyFocused());
    }

    @Test
    void testTurretSwitchesTargetWhenOutRange() {
        Turret turret = TurretFactory.createTurret(TurretType.SIMPLE, new Vec2D(0, 0));
        double range = turret.getMaxRange();
        Enemy e1 = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(range - 5, 0));
        Enemy e2 = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(10, 0));

        List<Projectile> projectiles = new ArrayList<>();
        List<Enemy> enemies = List.of(e1, e2);

        turret.update(projectiles, enemies);
        assertEquals(e1, projectiles.getFirst().getTarget());

        e1.setPosition(new Vec2D(range + 10, 0));

        int framesNeeded = (int)(1.0 / TowerDefense.DT);
        for (int i = 0; i < framesNeeded + 10; i++) turret.update(projectiles, enemies);

        turret.update(projectiles, enemies);
        assertEquals(e2, projectiles.getLast().getTarget());
        assertEquals(e2, turret.getEnemyFocused());
    }

    @Test
    void testTurretStopsShootingWhenNoEnemies() {
        Turret turret = TurretFactory.createTurret(TurretType.SIMPLE, new Vec2D(0, 0));
        List<Projectile> projectiles = new ArrayList<>();

        turret.update(projectiles, new ArrayList<>());

        assertTrue(projectiles.isEmpty());
        assertNull(turret.getEnemyFocused());
    }

    @Test
    void testTurretFireRatePrecision() {
        Turret turret = TurretFactory.createTurret(TurretType.SIMPLE, new Vec2D(0, 0));
        Enemy enemy = EnemyFactory.createEnemy(EnemyType.HEAVY, new Vec2D(10, 0));
        List<Projectile> projectiles = new ArrayList<>();

        turret.update(projectiles, List.of(enemy));
        assertEquals(1, projectiles.size());
        
        double cooldown = 1.0 / turret.getFireRate();
        int framesForCooldown = (int) Math.ceil(cooldown / TowerDefense.DT);
        
        for (int i = 0; i < framesForCooldown - 1; i++) {
            turret.update(projectiles, List.of(enemy));
        }
        assertEquals(1, projectiles.size());
        
        turret.update(projectiles, List.of(enemy));
        assertEquals(2, projectiles.size());
    }
}