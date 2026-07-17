package towerDefense;

import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class EnemyFactory {
    private static final Map<EnemyType, EnemyStats> enemyStats = new EnumMap<>(EnemyType.class);
    private static final Map<EnemyType, Queue<Enemy>> enemyPool = new EnumMap<>(EnemyType.class);

    static {
        enemyStats.put(EnemyType.SIMPLE, new EnemyStats(EnemyType.SIMPLE, 100, 100, 100,  1, 30, 10, 100));
        enemyStats.put(EnemyType.HEAVY,  new EnemyStats(EnemyType.HEAVY,  100, 100, 400, 3, 20,  30, 500));
        enemyStats.put(EnemyType.STRONG, new EnemyStats(EnemyType.STRONG, 100, 100, 200, 2, 30, 20, 200));

        for (EnemyType type : EnemyType.values()) {
            enemyPool.put(type, new LinkedList<>());
        }
    }

    public static void preWarmPool(EnemyType type, int count) {
        EnemyStats stats = enemyStats.get(type);
        if (stats == null) {
            throw new IllegalArgumentException("Stats not defined for: " + type);
        }

        Queue<Enemy> pool = enemyPool.get(type);
        Vec2D dummyPos = new Vec2D(0, 0);

        for (int i = 0; i < count; i++) {
            Enemy enemy = new Enemy(stats, dummyPos);
            enemy.takeDamage(stats.hp());
            pool.add(enemy);
        }
    }

    public static Enemy createEnemy(EnemyType type, Vec2D pos) {
        EnemyStats stats = enemyStats.get(type);
        if (stats == null) {
            throw new IllegalArgumentException("Stats not defined for: " + type);
        }

        Queue<Enemy> pool = enemyPool.get(type);
        if (!pool.isEmpty()) {
            Enemy enemy = pool.poll();
            enemy.reset(pos);
            return enemy;
        }

        return new Enemy(stats, pos);
    }

    public static void recycleEnemy(Enemy enemy) {
        if (enemy == null) return;
        enemyPool.get(enemy.getType()).add(enemy);
    }
}