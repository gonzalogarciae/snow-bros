# Snow Bros Remake

Recreación en Java del videojuego arcade Snow Bros, desarrollada en equipo para la materia Tecnología de Programación (Universidad Nacional del Sur, 2025).

## Funcionalidades

- Tres modos de juego: clásico, contrarreloj y supervivencia
- Enemigos con distintos comportamientos, power-ups, plataformas y obstáculos
- Dos estilos visuales intercambiables
- Registro de usuario y ranking de los 5 mejores puntajes
- Carga de niveles desde archivos de texto
- Sonido

## Diseño

El proyecto se modeló con diagramas UML antes de implementarlo (carpeta `Diagramas`).

| Patrón | Uso en el juego |
|---|---|
| Strategy | Modos de juego |
| Visitor | Colisiones entre entidades |
| Observer | Actualización de la interfaz gráfica |
| Factory | Estilos de sprites |

Se aplicaron programación orientada a objetos (herencia, polimorfismo, clases abstractas e interfaces) y principios SOLID.

## Tecnologías

Java, Java Swing, Java Sound, UML, Git y GitHub.

## Cómo ejecutarlo

1. Clonar el repositorio: `git clone https://github.com/gonzalogarciae/snow-bros.git`
2. Abrir el proyecto en un IDE de Java
3. Ejecutar la clase `src/Launcher/Launcher.java`

---

Proyecto académico sin fines comerciales, inspirado en el videojuego Snow Bros de Toaplan.
