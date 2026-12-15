Bloques de memoria

Juego de memoria para un jugador hecho en JavaFX (Java 17).
El tablero tiene bloques ocultos con símbolos que aparecen por parejas.
La partida se puede guardar en un archivo binario (`partida.ser`), cerrar el programa y continuarla después.

Trabajo individual: Rodrigo Berrio — Fundamentos de Programación Orientada a Eventos (FPOE 750014C), Universidad del Valle.

Niveles :
Facil, intermedio y avanzado

COmo se ejecuta:
1.Terminal (Windows), desde la carpeta del proyecto:**
2.IntelliJ IDEA:**

1.Abrir la carpeta del proyecto.
2.Esperar a que Maven descargue las dependencias.
3.Ejecutar la clase launcher.

Manera de jugar

a.Elegir un nivel y presionar Nueva partida. 
b.Hacer clic en dos bloques. Si coinciden, quedan visibles; si no, se ocultan después de un segundo. 
c.Guardar partida solo está activo entre intentos.
d.Continuar partida recupera la última partida guardada, incluso después de cerrar el programa.

El archivo `partida.ser` se crea en la carpeta del proyecto. Para empezar sin partida guardada, basta con borrarlo.

A continuacion la estructura Modelo-Vista-Controlador (MVC)
model: Nivel, Bloque, EstadoTurno y Partida. Las reglas del juego.
persistence: Persistencia_Juego. Guarda y carga la partida.
controller: JuegoController. Conecta la pantalla con el juego.
resources: juego-view.fxml. La pantalla, hecha en Scene Builder.
resultado de las pruebas mínimas

P01 Parejas y niveles: aprobada. Cada símbolo sale dos veces, las parejas quedan visibles, los bloques distintos se ocultan tras un segundo, los clics repetidos o durante la pausa no cuentan y el tablero se completa.
P02 Guardar y continuar: aprobada. Se guardó, se cerró, se reabrió y la partida siguió igual: mismo nivel, mismos símbolos, misma pareja visible y mismos intentos. Luego se terminó.
P03 Archivos con problemas: aprobada. Sin archivo dice "No hay una partida guardada". Con un archivo dañado avisa que no es válido y deja iniciar una partida nueva.