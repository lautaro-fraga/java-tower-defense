package towerDefense;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class EnemyTest {

    @Test
    void testEnemyTypesStats() {
        Enemy simple = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(0, 0));
        Enemy heavy = EnemyFactory.createEnemy(EnemyType.HEAVY, new Vec2D(0, 0));
        Enemy strong = EnemyFactory.createEnemy(EnemyType.STRONG, new Vec2D(0, 0));

        assertTrue(strong.getCurrentHealth() > simple.getCurrentHealth());
        assertTrue(heavy.getCurrentHealth() > strong.getCurrentHealth());
        assertTrue(heavy.getDamage() > simple.getDamage());
        assertEquals(0, simple.getCurrentPathIndex());
    }

    @Test
    void testEnemyDeathSequence() {
        Enemy e = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(0, 0));
        e.takeDamage(e.getHp());

        Event event = e.update(List.of(new Vec2D(10, 10)));

        assertEquals(Event.ENEMY_DEATH, event);
        assertTrue(e.isDead());
    }

    @Test
    void testEnemyReachesBase() {
        Enemy e = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(0, 0));
        Event event = e.update(List.of());
        assertEquals(Event.ENEMY_HIT, event);
    }

    @Test
    void testEnemyMovementDirection() {
        Vec2D start = new Vec2D(0, 0);
        Vec2D target = new Vec2D(0, 100);
        Enemy e = EnemyFactory.createEnemy(EnemyType.SIMPLE, start);

        e.update(List.of(target));

        assertTrue(e.getPosition().getY() > 0);
        assertEquals(0, e.getPosition().getX());
    }

    @Test
    void testTakeDamageDoesNotGoBelowZero() {
        Enemy e = EnemyFactory.createEnemy(EnemyType.SIMPLE, new Vec2D(0, 0));
        e.takeDamage(e.getHp() + 10);
        e.update(List.of());
        assertEquals(0, e.getCurrentHealth());
        assertTrue(e.isDead());
    }
}