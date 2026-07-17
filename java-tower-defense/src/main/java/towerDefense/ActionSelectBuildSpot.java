package towerDefense;

public class ActionSelectBuildSpot implements Action {
    private final int index;

    public ActionSelectBuildSpot(int index) {
        this.index = index;
    }

    @Override
    public void apply(TowerDefense towerDefense) {
        towerDefense.selectBuildSpot(index);
    }
}
