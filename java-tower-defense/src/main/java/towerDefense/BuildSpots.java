package towerDefense;


import java.util.ArrayList;
import java.util.List;

public class BuildSpots {
    private final List<BuildSpot> buildSpots = new ArrayList<>();
    private int selectedBuildSpot;

    public List<BuildSpot> getBuildSpots() {
        return this.buildSpots;
    }

    public List<Turret> getTurrets() {
        List<Turret> turrets = new ArrayList<>();
        for (BuildSpot buildSpot : buildSpots) {
            Turret turret = buildSpot.getTurret();
            if (turret != null) {
                turrets.add(turret);
            }
        }
        return turrets;
    }

    public void setSelectedBuildSpot(int selectedBuildSpot) {
        this.selectedBuildSpot = selectedBuildSpot;
    }

    public boolean placeTurret(TurretType type) {
        if (selectedBuildSpot >= 0 && selectedBuildSpot < buildSpots.size() && isTurretPlaceable(type, selectedBuildSpot)) {
            Turret turret = TurretFactory.createTurret(type, buildSpots.get(selectedBuildSpot).getPosition());
            buildSpots.get(selectedBuildSpot).placeTurret(turret);
            return true;
        }
        return false;
    }

    public void add(BuildSpot buildSpot) {
        buildSpots.add(buildSpot);
    }

    public int size() {
        return buildSpots.size();
    }

    private boolean isTurretPlaceable(TurretType type, int index) {
        if (index < 0 || index >= buildSpots.size()) return false;
        return buildSpots.get(index).getTurret() == null || buildSpots.get(index).getTurret().getType() != type;
    }
}
