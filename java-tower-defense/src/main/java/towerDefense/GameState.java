package towerDefense;

import java.util.*;

public class GameState {
    private int currency;
    private int points;
    private BuildSpots buildSpots;
    private PlayerBase playerBase;
    private List<Vec2D> path;
    private EnemyBase enemyBase;
    private final Map<TurretType, Integer> turretCosts = new HashMap<TurretType, Integer>();
    private GameMap gameMap;
    private TurretType pendingTurret = null;
    private final List<Event> pendingEvents = new ArrayList<>();
    private final List<Enemy> enemiesAlive = new LinkedList<>();
    private final List<Enemy> removalBuffer = new ArrayList<>();
    private final List<Projectile> projectiles = new LinkedList<>();
    private final List<Projectile> projectileRemovalBuffer = new ArrayList<>();

    public GameState() {
        initializeTurretCosts();
    }

    private void initializeTurretCosts() {
        turretCosts.put(TurretType.SIMPLE, TurretFactory.getCost(TurretType.SIMPLE));
        turretCosts.put(TurretType.FAST, TurretFactory.getCost(TurretType.FAST));
        turretCosts.put(TurretType.POWERFUL, TurretFactory.getCost(TurretType.POWERFUL));
    }

    public int getCurrency() {
        return currency;
    }

    public int getPoints() {
        return points;
    }

    public List<Enemy> getEnemies() {
        return enemiesAlive;
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    public PlayerBase getPlayerBase() {
        return this.playerBase;
    }

    public BuildSpots getBuildSpots() {
        return buildSpots;
    }

    public void selectTurret(TurretType type) {
        this.pendingTurret = type;
    }

    public void selectBuildSpot(int index) {
        buildSpots.setSelectedBuildSpot(index);
        if (pendingTurret != null) {
            int cost = turretCosts.get(pendingTurret);
            if (currency >= cost && buildSpots.placeTurret(pendingTurret)) {
                this.currency -= cost;
                pendingTurret = null;
                pendingEvents.add(Event.BUILD);
            }
        }
    }

    public List<Event> update() {
        List<Event> frameEvents = new ArrayList<>(pendingEvents);
        pendingEvents.clear();

        updateEnemyBase(frameEvents);
        updateTurrets(frameEvents);
        updateEnemies(frameEvents);
        updateProjectiles();
        cleanupEntities();
        checkGameState(frameEvents);

        return frameEvents;
    }

    private void updateEnemyBase(List<Event> events) {
        Enemy newEnemy = enemyBase.update();
        if (newEnemy != null) {
            enemiesAlive.add(newEnemy);
            events.add(Event.ENEMY_SPAWN);
        }
    }

    private void updateTurrets(List<Event> events) {
        for (Turret turret : buildSpots.getTurrets()) {
            var event = turret.update(projectiles, enemiesAlive);
            if (event != null) {
                events.add(event);
            }
        }
    }

    private void updateEnemies(List<Event> events) {
        for (Enemy e : enemiesAlive) {
            var event = e.update(path);

            if (e.isDead() || event == Event.ENEMY_DEATH || event == Event.ENEMY_HIT) {
                if (event == Event.ENEMY_DEATH) {
                    this.currency += e.getLoot();
                    this.points += e.getPoints();
                } else if (event == Event.ENEMY_HIT) {
                    applyBaseDamage(e.getDamage(), events);
                }
                if (event != null) events.add(event);
            }
        }
    }

    private void cleanupEntities() {
        for (Projectile p : projectiles) {
            if (!p.isActive()) {
                projectileRemovalBuffer.add(p);
                ProjectileFactory.recycle(p);
            }
        }
        if (!projectileRemovalBuffer.isEmpty()) {
            projectiles.removeAll(projectileRemovalBuffer);
            projectileRemovalBuffer.clear();
        }

        for (Enemy e : enemiesAlive) {
            if (e.isDead()) {
                removalBuffer.add(e);
                EnemyFactory.recycleEnemy(e);
            }
        }

        if (!removalBuffer.isEmpty()) {
            enemiesAlive.removeAll(removalBuffer);
            removalBuffer.clear();
        }
    }

    public void loadLevel(int currency, PlayerBase playerBase, BuildSpots buildSpots, EnemyBase enemyBase, List<Vec2D> path, GameMap gameMap) {
        this.currency = currency;
        this.playerBase = playerBase;
        this.buildSpots = buildSpots;
        this.enemyBase = enemyBase;
        this.path = path;
        this.gameMap = gameMap;

        EnemyFactory.preWarmPool(EnemyType.SIMPLE, 20);
        EnemyFactory.preWarmPool(EnemyType.HEAVY, 10);
        EnemyFactory.preWarmPool(EnemyType.STRONG, 5);
        ProjectileFactory.preWarm(150);
    }

    private void applyBaseDamage(int damage, List<Event> events) {
        this.playerBase.recieveDamage(damage);
        if (this.playerBase.isDestroyed()) {
            events.add(Event.LOSE);
        }
    }

    private void updateProjectiles() {
        for (Projectile projectile : projectiles) {
            projectile.update(TowerDefense.DT);
        }
    }

    private void checkGameState(List<Event> events) {
        if (this.enemyBase.isFinished() && this.enemiesAlive.isEmpty()) {
            events.add(Event.WIN);
        }
    }

    public void reset() {
        this.currency = 0;
        this.points = 0;
        this.buildSpots = null;
        this.playerBase = null;
        this.path = null;
        this.enemyBase = null;
        this.enemiesAlive.clear();
        this.projectiles.clear();
    }
}
