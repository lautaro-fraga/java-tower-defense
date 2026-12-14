<p align="right">
  <b>English</b> | <a href="README.es.md">Español</a>
</p>

# Tower Defense in Java

A Tower Defense game developed in Java. The project was designed using Object-Oriented Programming (OOP) principles and structured following the Model–View–Controller (MVC) architectural pattern to separate the game logic from the graphical user interface.

**Technologies used:**

* Java 25
* JavaFX 25 (GUI and Multimedia)
* JUnit Jupiter (Unit Testing)
* Maven (Dependency Management)

---

### Academic Background

This project began as a programming assignment for the Essaya course of *Programming Paradigms* at FIUBA, with the goal of evaluating the correct application of Object-Oriented Programming principles.

---

### Refactoring and Performance Improvements

After the academic submission, I refactored the codebase to improve both performance and the overall architectural design:

* **Eliminating redundant class hierarchies (using `Records`):** Originally, the game used abstract classes with multiple subclasses for each enemy and turret type. Since their behavior was identical and only their attributes differed, I consolidated them into a single `Enemy` class and a single `Turret` class. The base statistics for each type are now modeled using Java `Records` and stored in hash maps within the `EnemyFactory` and `TurretFactory` classes. Individual instances only store a reference to their corresponding `Record`, avoiding the duplication of static data in memory.

* **Object Pooling:** I implemented an object pooling system for spawning enemies and projectiles. Instead of constantly creating and destroying objects, defeated enemies are deactivated and recycled for future waves, while projectiles are deactivated upon impact and reused for subsequent shots. This reduces the workload of the garbage collector and improves overall performance.

---

### Running the Application

**Prerequisites:**

* JDK 25 or later.
* Apache Maven installed.

To run the game, open a terminal in the project's root directory (where the `pom.xml` file is located) and use the included JavaFX plugin:

```bash
mvn clean javafx:run
```

To run the unit test suite:

```bash
mvn test
```

---

### Controls

The game is played entirely with the mouse. To place a turret, click on the desired turret type in the shop, then click on one of the available building spots. A turret can be replaced at any time by selecting a different turret type and clicking on an occupied building spot.

---

### Asset Credits

The sprites used in the game were provided by the course staff, and the sound effects were obtained from pixabay.com/sound-effects/.

---

### Acknowledgments

I would like to thank Professor Diego Essaya, Head of Practical Assignments Santiago Maraggi, Teaching Assistant Luca Salluzzi, who reviewed the assignment, and Luca Ezequiel Ranieli, my teammate for the original project.

