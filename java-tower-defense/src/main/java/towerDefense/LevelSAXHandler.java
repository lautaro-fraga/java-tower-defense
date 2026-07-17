    package towerDefense;


    import org.xml.sax.Attributes;
    import org.xml.sax.helpers.DefaultHandler;

    import java.util.ArrayList;
    import java.util.List;

    public class LevelSAXHandler extends DefaultHandler {
        private int row;
        private int col;
        private List<Vec2D> path;
        private GameMap gameMap;
        private PlayerBase playerBase;
        private int initialMoney;
        private EnemyBase enemyBase;
        private Vec2D initialEnemyPos;
        private BuildSpot newBuildSpot;
        private final BuildSpots buildSpots = new BuildSpots();
        private final StringBuilder text = new StringBuilder();

        @Override
        public void startElement(String uri, String localName,String qName, Attributes attributes) {
            if (qName.equals("map")) {
                row = 0;
                col = 0;
                gameMap = new GameMap();
            }
            if (qName.equals("wave")) {
                enemyBase = new EnemyBase(initialEnemyPos);
            }
            if (qName.equals("enemyPath")) {
                path = new ArrayList<>();
            }
            if (qName.equals("path")) {
                int row = Integer.parseInt(attributes.getValue("row"));
                int col = Integer.parseInt(attributes.getValue("col"));
                path.add(new Vec2D(scaleToMap(col),scaleToMap(row)));
                if (initialEnemyPos == null) {
                    initialEnemyPos = path.getFirst().copy();
                }
            }
            if (qName.equals("enemy")) {
                enemyBase.setSpawnPos(initialEnemyPos);
                String enemyType = attributes.getValue("type");
                double spawnDelay = Double.parseDouble(attributes.getValue("delay"));
                if (enemyType.equals("Simple")) {
                    enemyBase.addEnemy(EnemyType.SIMPLE,spawnDelay);
                }
                if (enemyType.equals("Heavy")) {
                    enemyBase.addEnemy(EnemyType.HEAVY,spawnDelay);
                }
                if (enemyType.equals("Strong")) {
                    enemyBase.addEnemy(EnemyType.STRONG,spawnDelay);
                }
            }
            text.setLength(0);
        }

        @Override
        public void characters(char[] ch, int start, int length) {
            text.append(ch, start, length);
        }

        @Override
        public void endElement(String uri, String localName, String qName) {
            if (qName.equals("row")) {
                row++;
                col = 0;
            }
            if (qName.equals("col")) {
                Vec2D actualPos = new Vec2D(scaleToMap(col),scaleToMap(row));
                String type = text.toString();
                switch (type){
                    case "PB":
                        playerBase = new PlayerBase(actualPos);
                        break;
                    case "B":
                        buildSpots.add(new BuildSpot(actualPos));
                        break;
                    case "BT":
                        newBuildSpot = new BuildSpot(actualPos);
                        newBuildSpot.placeTurret(TurretFactory.createTurret(TurretType.SIMPLE,actualPos.copy()));
                        buildSpots.add(newBuildSpot);
                        break;
                    case "BF":
                        newBuildSpot = new BuildSpot(actualPos);
                        newBuildSpot.placeTurret(TurretFactory.createTurret(TurretType.FAST,actualPos.copy()));
                        buildSpots.add(newBuildSpot);
                        break;
                    case "BP":
                        newBuildSpot = new BuildSpot(actualPos);
                        newBuildSpot.placeTurret(TurretFactory.createTurret(TurretType.POWERFUL,actualPos.copy()));
                        buildSpots.add(newBuildSpot);
                        break;
                    default:
                        TerrainPiece terrainPiece = new TerrainPiece(actualPos);
                        gameMap.add(terrainPiece,type);
                        break;
                }
                col++;
            }

            if (qName.equals("money")) {
                String valor = text.toString().trim();
                if (!valor.isEmpty()) {
                    this.initialMoney = Integer.parseInt(valor);
                }
            }
            text.setLength(0);
        }

        public int getInitialMoney() {
            return initialMoney;
        }
        public GameMap getGameMap() {
            return gameMap;
        }
        public PlayerBase getPlayerBase() {
            return playerBase;
        }
        public BuildSpots getBuildSpots() {
            return buildSpots;
        }
        public List<Vec2D> getPath() {
            return path;
        }
        public EnemyBase getEnemyBase() {
            return enemyBase;
        }

        private double scaleToMap(double num) {
            int scale = 100;
            int center = 50;
            return (num* scale)+ center;
        }
    }

