package towerDefense;

import java.util.ArrayDeque;
import java.util.Queue;

public class EnemyBase {
    private boolean hasStarted = false;
    private Vec2D spawnPos;
    private final Queue<EnemySpawnInfo> spawnQueue;
    private double spawnTimer = 0;

    public EnemyBase(Vec2D spawnPos) {
        this.spawnPos = spawnPos;
        this.spawnQueue = new ArrayDeque<>();
    }

    public void setSpawnPos(Vec2D initialEnemyPos) {
        this.spawnPos = initialEnemyPos;
    }

    public Enemy update() {
        if (spawnQueue.isEmpty()){ return null; }
        spawnTimer += TowerDefense.DT;
        EnemySpawnInfo nextSpawn = spawnQueue.peek();
        if (nextSpawn == null){
            spawnQueue.poll();
            return null;
        }
        if (spawnTimer >= nextSpawn.spawnDelay()) {
            spawnQueue.poll();
            spawnTimer -= nextSpawn.spawnDelay();
            return EnemyFactory.createEnemy(nextSpawn.type(), spawnPos);
        }
        return null;
    }

    public void addEnemy(EnemyType enemy, double delay) {
        spawnQueue.add(new EnemySpawnInfo(enemy,delay));
        hasStarted = true;
    }

    public boolean isFinished() {
        return this.hasStarted && this.spawnQueue.isEmpty();
    }

}