package co.edu.univalle.memoria.persistence;

import co.edu.univalle.memoria.model.Partida;

import java.io.IOException;
import java.nio.file.Path;  // Libreria para direcciones de archivo0
import java.io.ObjectOutputStream;
import java.nio.file.Files;


public class Persistencia_Juego {
    private static final Path RUTA = Path.of("partida.ser");

    public void guargarJuego(Partida partida) throws IOException {

        try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(RUTA)))
        {
            salida.writeObject(partida);
        }

    }




}



