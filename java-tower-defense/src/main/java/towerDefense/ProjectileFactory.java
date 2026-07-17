package towerDefense;

import java.util.ArrayDeque;
import java.util.Queue;

public class ProjectileFactory {
    private static final Queue<Projectile> pool = new ArrayDeque<>();

    public static void preWarm(int count) {
        for (int i = 0; i < count; i++) {
            Projectile p = new Projectile(new Vec2D(0, 0), null, 0, 0);
            p.reset(new Vec2D(0,0), null, 0, 0);
            recycle(p);
        }
    }

    public static Projectile acquire(Vec2D startPos, Enemy target, int damage, double speed) {
        if (!pool.isEmpty()) {
            Projectile projectile = pool.poll();
            projectile.reset(startPos, target, damage, speed);
            return projectile;
        }
        return new Projectile(startPos, target, damage, speed);
    }

    public static void recycle(Projectile projectile) {
        if (projectile == null) return;
        projectile.reset(new Vec2D(0, 0), null, 0, 0);
        pool.add(projectile);
    }
}