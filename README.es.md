<p align="right">
  <a href="README.md">English</a> | <b>Español</b>
</p>

# Tower Defense en Java

Videojuego del género Tower Defense desarrollado en Java. El proyecto fue diseñado aplicando conceptos de Programación Orientada a Objetos (POO) y estructurado bajo el patrón arquitectónico Modelo-Vista-Controlador (MVC) para separar la lógica de negocio de la interfaz gráfica.

**Tecnologías utilizadas:**
* Java 25
* JavaFX 25 (Interfaz Gráfica y Multimedia)
* JUnit Jupiter (Pruebas Unitarias)
* Maven (Gestión de dependencias)

---

### Contexto Académico

Este proyecto comenzó como un trabajo práctico para el curso Essaya de la materia Paradigmas de Programación de la FIUBA, con el objetivo de evaluar la correcta aplicación de la Programación Orientada a Objetos.

---

### Refactorización y Mejoras de Rendimiento

Tras la finalización académica del proyecto, realicé una refactorización del código base para optimizar el rendimiento y mejorar el diseño arquitectónico:

* **Eliminación de jerarquías redundantes (Uso de `Records`):** Originalmente, el juego utilizaba clases abstractas con múltiples subclases para cada tipo de enemigo y torreta. Dado que el comportamiento era idéntico y solo variaban los atributos, unifiqué las entidades en una única clase `Enemy` y una clase `Turret`. Las estadísticas base de cada tipo ahora se modelan utilizando `Records` de Java y se almacenan en un diccionario en las clases `EnemyFactory` y `TurretFactory`. Las instancias individuales solo guardan una referencia a su `Record` correspondiente, evitando la duplicación de datos estáticos en memoria.

* **Object Pooling:** Implementé un sistema de *Pool* de objetos para el *spawn* de los enemigos y de los proyectiles. En lugar de instanciar y destruir objetos constantemente, los enemigos derrotados se desactivan y se reciclan para las siguientes oleadas y los proyectiles se desactivan cuando impactan y se reciclan en un disparo posterior, reduciendo la carga del *Garbage Collector* y mejorando el rendimiento.

---

### Instrucciones de Ejecución

**Requisitos previos:** * JDK 25 o superior.
* Apache Maven instalado.

Para ejecutar el juego, abrir una terminal en el directorio raíz del proyecto (donde se encuentra el archivo `pom.xml`) y utilizar el plugin de JavaFX incluido:

```bash
mvn clean javafx:run
```
Para ejecutar la suite de pruebas unitarias:

```bash
mvn test
```

---

### Controles:

El juego usa únicamente el mouse. Para colocar una torreta se debe clickear el tipo de torreta en la tienda y luego clickear en alguno de los puestos de construcción. Puede colocarse una torreta de otro tipo en un puesto en el que ya hay una torreta colocada, reemplazando la torreta que se encontraba en dicho puesto. 

---

### Créditos sobre assets utilizados

Los sprites que utilizamos son los que brindó la cátedra y los sonidos fueron obtenidos de pixabay.com/sound-effects/.

---

### Agradecimientos

Agradezco al profesor Diego Essaya, al JTP Santiago Maraggi, al ayudante de cátedra Luca Salluzzi, que fue el corrector del trabajo práctico y a Luca Ezequiel Ranieli, que fue mi compañero en el trabajo práctico.
