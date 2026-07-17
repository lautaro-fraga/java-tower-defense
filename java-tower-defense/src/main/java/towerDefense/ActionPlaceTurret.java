package towerDefense;

public class ActionPlaceTurret implements Action {
    private final TurretType turretType;

    public ActionPlaceTurret(TurretType turretType) {
        this.turretType = turretType;
    }

    @Override
    public void apply(TowerDefense towerDefense) {
        towerDefense.placeTurret(turretType);
    }
}
