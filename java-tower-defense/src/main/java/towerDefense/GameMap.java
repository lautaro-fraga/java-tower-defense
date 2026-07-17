package towerDefense;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameMap {
    private final Map<String, List<TerrainPiece>> pieces = new HashMap<>();

    GameMap() {
        initMap();
    }

    public void add(TerrainPiece terrainPiece, String type) throws IllegalArgumentException {
        if (!pieces.containsKey(type)) {
            throw new IllegalArgumentException("invalid terrain type");
        }
        pieces.get(type).add(terrainPiece);
    }

    public List<TerrainPiece> getTerrain() {
        return pieces.get("C");
    }

    public List<TerrainPiece> gethPath() {
        return pieces.get("H");
    }

    public List<TerrainPiece> getvPath() {
        return pieces.get("V");
    }

    public List<TerrainPiece> getUrPath() {
        return pieces.get("UR");
    }

    public List<TerrainPiece> getUlPath() {
        return pieces.get("UL");
    }

    public List<TerrainPiece> getDrPath() {
        return pieces.get("DR");
    }

    public List<TerrainPiece> getDlPath() {
        return pieces.get("DL");
    }

    private void initMap() {
        pieces.put("C", new ArrayList<>());
        pieces.put("H", new ArrayList<>());
        pieces.put("V", new ArrayList<>());
        pieces.put("UR", new ArrayList<>());
        pieces.put("UL", new ArrayList<>());
        pieces.put("DR", new ArrayList<>());
        pieces.put("DL", new ArrayList<>());
    }
}
