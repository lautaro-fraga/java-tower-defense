package towerDefense;

public record EnemyStats(
        EnemyType type,
        double height,
        double width,
        int hp,
        int damage,
        double speed,
        int loot,
        int points
){
}
