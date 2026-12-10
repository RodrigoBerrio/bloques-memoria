package co.edu.univalle.memoria.model;

public enum EstadoTurno {

    //Primer momento : Apertura del primer bloque
    //Segundo momento : Apertura segundo bloque

    ESPERANDO_PRIMER_BLOQUE,
    ESPERANDO_SEGUNDO_BLOQUE,
    EN_PAUSA;

    /**
     * Indica si en este momento del turno se puede seleccionar un bloque.
     * Durante la pausa,es decir, dos bloques no coincidieron) los clics se ignoran
     * @return true si el estado no es EN_PAUSA, flase si está en pausa
     */
    public boolean permitirSeleccionar() {
        if (this != EN_PAUSA) {
            return true;        //NO ESTA EN PAUSA
        } else {
            return false;       //ESTÁ EN PAUSA
        }
    }

    //Para poder guardar la partida, solo se puede cuando el tablero
    //está listo para un nuevo intento
    public boolean permitirGuardar() {
        if (this == ESPERANDO_PRIMER_BLOQUE) {
            return true;        //EL TABLERO ESTÁ LISTO
        } else {
            return false;
        }
    }

}
