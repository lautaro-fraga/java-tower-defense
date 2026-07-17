package towerDefense;

import javax.xml.XMLConstants;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.util.List;

public class TowerDefense {
    public static final int FPS = 60;
    public static final long MS_PER_FRAME = 1000 / FPS;
    public static final double DT = 1.0 / FPS;
    private int nextLevel = 1;
    private final int lastLevel = 3;
    private final GameState state;

    public TowerDefense() {
        state = new GameState();
    }

    public GameState getGameState() {
        return state;
    }

    public int getTotalLevels() {
        return this.lastLevel;
    }

    public void reset() {
        nextLevel = 1;
        state.reset();
    }

    public void loadNextLevel() throws Exception {
        if (nextLevel > lastLevel) {
            throw new IllegalArgumentException("Level not implemented yet");
        }
        SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        Schema schema = factory.newSchema(new StreamSource(getClass().getResourceAsStream("/Levels/levelChecker.xsd")));
        Validator validator = schema.newValidator();
        validator.validate(new StreamSource(getClass().getResourceAsStream("/Levels/level" + nextLevel + ".xml")));
        SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
        LevelSAXHandler handler = new LevelSAXHandler();
        parser.parse(getClass().getResourceAsStream("/Levels/level" + nextLevel + ".xml"), handler);
        state.loadLevel(handler.getInitialMoney(), handler.getPlayerBase(), handler.getBuildSpots(), handler.getEnemyBase(), handler.getPath(), handler.getGameMap());
        nextLevel++;
    }

    public List<Event> update(Iterable<Action> actions) {
        for (var action : actions)
            action.apply(this);
        return state.update();
    }

    public void placeTurret(TurretType type) {
        state.selectTurret(type);
    }

    public void selectBuildSpot(int index) {
        state.selectBuildSpot(index);
    }
}
