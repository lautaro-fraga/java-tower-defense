package towerDefense;

public record TurretStats(
        TurretType type,
        double height,
        double width,
        int damage,
        int maxRange,
        int fireRate, //bullets per second
        int cost
) {
}
