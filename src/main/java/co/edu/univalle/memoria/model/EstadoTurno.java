package co.edu.univalle.memoria.model;

public enum EstadoTurno {

    //Primer momento : Apertura del primer bloque
    //Segundo momento : Apertura segundo bloque

    ESPERANDO_PRIMER_BLOQUE,
    ESPERANDO_SEGUNDO_BLOQUE,
    EN_PAUSA;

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
