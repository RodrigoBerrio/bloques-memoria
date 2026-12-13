package co.edu.univalle.memoria.persistence;

import co.edu.univalle.memoria.model.Partida;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.file.Path;  // Libreria para direcciones de archivo0
import java.io.ObjectOutputStream;
import java.nio.file.Files;


public class Persistencia_Juego {
    private static final Path RUTA = Path.of("partida.ser");

    public void guargarJuego(Partida partida) throws IOException {

        try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(RUTA))) {
            salida.writeObject(partida);
        }

    }

    public Partida cargarJuego() throws IOException, ClassNotFoundException {
        //Se abre el archivo para leer, se cierra solo al terminar
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(RUTA))) {

            Object leido = entrada.readObject();
            //lee los bytes , construir el objeto y avisar a Java que es una Partida
            if (leido instanceof Partida){
                Partida partida = (Partida) leido;

                //Retornar a quien la pidió
                return partida;
            }else {
                throw new IOException("El archivo no tiene partida correcta");
            }
        }
    }

    // le pregunta al sistema si ya hay una partida guardada en el disco
    public boolean hayPartidaGuardada() {

        //preguntar al disco si existe el archivo en RUTA
        if (Files.exists(RUTA)) {
            return true;    // si hay juego archivado, se puede ofrecer "Continuar"
        } else {
            return false;   // si no hay juego archivado "No hay una partida guardada"
        }

    }


}



