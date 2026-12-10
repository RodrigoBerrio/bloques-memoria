package co.edu.univalle.memoria.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Partida implements Serializable {

    //Los símbolos en la lista para el juego

    private static final String[] SIMBOLOS = {
            "★", "◆", "●", "▲", "■", "♥",
            "♣", "♠", "☀", "☂", "♪", "✿"
    };

    //Atributos de las diferentes clases
    //la partida tiene un nivel, sus bloques, el estado del turno y los intentos
    private final Nivel nivel;
    private final List<Bloque> bloques;
    private EstadoTurno estado;
    private int intentosJuego;
    private int posicionPrimero;
    private int posicionSegundo;

    //Constructor que prepara el tablero nuevo para el nivel elegido

    public Partida(Nivel nivel) {
        this.nivel = nivel;

        //Creamos la lista vacía de bloques
        this.bloques = new ArrayList<>();

        //Creamos un ciclo for para las parejas para agregar dos bloques
        for (int i = 0; i < nivel.getTotalParejas(); i++) {
            String simbolo = SIMBOLOS[i];
            Bloque primerBloque = new Bloque(simbolo); //Creamos el bloque
            bloques.add(primerBloque);       //Lo metemos en la lista
            Bloque segundoBloque = new Bloque(simbolo);
            bloques.add(segundoBloque);
        }
        //Ahora mezclamos los bloque con el método java shufle
        Collections.shuffle(bloques);

        //Estado inicial del juego
        this.estado = EstadoTurno.ESPERANDO_PRIMER_BLOQUE;
        this.intentosJuego = 0;
        this.posicionPrimero = -1;     //Valor centinela, significa no hay bloque volteado
        this.posicionSegundo = -1;
    }

    //getter, para que controller lea el juego (partida)


    public Nivel getNivel() {
        return nivel;
    }

    public List<Bloque> getBloques() {
        return bloques;
    }

    public EstadoTurno getEstado() {
        return estado;
    }

    public int getIntentosJuego() {
        return intentosJuego;
    }

    public boolean seleccionarBloque(int posicion) {

        //en pausa, el clic se ignora
        if (!estado.permitirSeleccionar()) {
            return false;
        }

        Bloque bloqueElegido = bloques.get(posicion);

        //Bloque emparejado, no cuenta como jugada
        if (bloqueElegido.isEmparejado()) {
            return false;
        }
        //Primer bloque del turno, tenerlo ahi hasta que llegue el segundo
        if (estado == EstadoTurno.ESPERANDO_PRIMER_BLOQUE) {
            posicionPrimero = posicion;
            estado = EstadoTurno.ESPERANDO_SEGUNDO_BLOQUE;
            return true;
        }

        //Segundo bloque del turno, el mismo bloque otra vez, no  cuenta como jugada
        if (posicion == posicionPrimero) {
            return false;
        }

        //Recordar el segundo y sumar el intento
        posicionSegundo = posicion;
        intentosJuego = intentosJuego + 1;


        Bloque primerBloque = bloques.get(posicionPrimero);
        Bloque segundoBloque = bloques.get(posicionSegundo);
        if (primerBloque.coincideCon(segundoBloque)) {
            // Coinciden: quedan emparejados y empieza un nuevo turno
            primerBloque.marcarEmparejado();
            segundoBloque.marcarEmparejado();
            posicionPrimero = -1;
            posicionSegundo = -1;
            estado = EstadoTurno.ESPERANDO_PRIMER_BLOQUE;
        } else {
            // No coinciden: pausa (el controlador los ocultará después de 1 s)
            estado = EstadoTurno.EN_PAUSA;
        }
        return true;
    }

    //terminar la pausa, se oculktadn los dos bloques que no coinciden
    public void terminarPausa() {
        if (estado == EstadoTurno.EN_PAUSA) {
            posicionPrimero = -1;
            posicionSegundo = -1;
            estado = EstadoTurno.ESPERANDO_PRIMER_BLOQUE;
        }
    }

    public boolean estaVisible(int posicion) {
        Bloque bloque = bloques.get(posicion);
        if (bloque.isEmparejado()) {
            return true;             // pareja encontrada, siempre visible
        }
        if (posicion == posicionPrimero) {
            return true;             // primer bloque volteado del turno
        }
        if (posicion == posicionSegundo) {
            return true;             // segundo bloque volteado del turno
        }
        return false;                // en cualquier otro caso, ocultese
    }

    //parejas encontradas, se calculan contando los bloques que se emparejan
    public int getParejasEncontradas() {
        int emparejados = 0;
        for (Bloque bloque : bloques) {
            if (bloque.isEmparejado()) {
                emparejados = emparejados + 1;
            }
        }
        return emparejados / 2;

    }

    //Se pregunta si se encontraron todas las parejas
    public boolean estaTerminada() {
        if (getParejasEncontradas() == nivel.getTotalParejas()) {
            return true;
        } else {
            return false;
        }
    }

    //Se pregunta si se puede guardar entre intentos y con la partida corriendo
    public boolean puedeGuardarse() {
        if (estado.permitirGuardar() && !estaTerminada()) {
            return true;
        } else {
            return false;
        }
    }


}
