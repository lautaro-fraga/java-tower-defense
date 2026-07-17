package towerDefense;

import java.util.EnumMap;
import java.util.Map;

public class TurretFactory {
    private static final Map<TurretType, TurretStats> turretStats = new EnumMap<>(TurretType.class);

    static {
        turretStats.put(TurretType.SIMPLE,
                new TurretStats(TurretType.SIMPLE, 100, 100, 10, 150, 1, 50));
        turretStats.put(TurretType.FAST,
                new TurretStats(TurretType.FAST, 100, 100, 10, 120, 5, 100));
        turretStats.put(TurretType.POWERFUL,
                new TurretStats(TurretType.POWERFUL, 100, 100, 30, 200, 1, 200));
    }

    public static Turret createTurret(TurretType type, Vec2D pos) {
        TurretStats stats = turretStats.get(type);
        if (stats == null) {
            throw new IllegalArgumentException("Stats undefined for type: " + type);
        }
        return new Turret(stats, pos);
    }

    public static int getCost(TurretType type) {
        TurretStats stats = turretStats.get(type);
        return stats != null ? stats.cost() : 0;
    }
}