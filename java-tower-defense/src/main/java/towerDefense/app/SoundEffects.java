    package towerDefense.app;

    import javafx.scene.media.AudioClip;
    import towerDefense.Event;

    import java.util.EnumMap;

    public class SoundEffects {
        private final EnumMap<Event, AudioClip> sfx;

        public SoundEffects() {
            sfx = new EnumMap<>(Event.class);
            for (Event e : Event.values()) {
                var resourcePath = getResourcePath("Sounds/%s.mp3".formatted(e.name()));
                var audio = new AudioClip(resourcePath);
                sfx.put(e, audio);
            }
            setVolumes();
        }

        public void play(Event e) {
            sfx.get(e).play();
        }

        private String getResourcePath(String path) {
            var resourcePath = "/%s".formatted(path);
            var resource = getClass().getResource(resourcePath);
            if (resource == null) {
                throw new RuntimeException("could not load resource '%s'".formatted(resourcePath));
            }
            return resource.toExternalForm();
        }

        private void setVolumes() {
            sfx.get(Event.SHOOT).setVolume(0.35);
            sfx.get(Event.ENEMY_DEATH).setVolume(0.5);
            sfx.get(Event.ENEMY_SPAWN).setVolume(0.3);
            sfx.get(Event.ENEMY_SPAWN).setPan(-1.0);
        }
    }