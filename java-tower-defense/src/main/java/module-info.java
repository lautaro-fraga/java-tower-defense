module towerDefense {
    requires javafx.controls;
    requires java.xml;
    requires javafx.media;
    requires java.desktop;
    requires org.junit.jupiter.api;
    exports towerDefense;
    exports towerDefense.app;
    opens towerDefense to org.junit.platform.commons;
}
