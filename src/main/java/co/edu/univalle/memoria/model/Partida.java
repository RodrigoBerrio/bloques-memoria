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
}
