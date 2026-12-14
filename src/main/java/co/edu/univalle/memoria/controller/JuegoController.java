package co.edu.univalle.memoria.controller;

import co.edu.univalle.memoria.model.Nivel;

import co.edu.univalle.memoria.persistence.Persistencia_Juego;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import co.edu.univalle.memoria.model.Partida;

import java.util.ArrayList;
import java.util.List;

import javafx.util.Duration;
import javafx.animation.PauseTransition;
import co.edu.univalle.memoria.model.EstadoTurno;

import java.io.IOException;

public class JuegoController {

    // Debemos colocar exactamente el mismo nombre que su fx:id
    @FXML
    private ComboBox<Nivel> cmbNivel;
    @FXML
    private Button btnNuevaPartida;
    @FXML
    private Button btnGuardarPartida;
    @FXML
    private Button btnContinuarPartida;
    @FXML
    private Label lblNivel;
    @FXML
    private Label lblIntentos;
    @FXML
    private Label lblParejas;
    @FXML
    private Label lblMensaje;
    @FXML
    private GridPane gridTablero;

    private Partida partida;

    private final List<Button> botones = new ArrayList<>();
    private final Persistencia_Juego persistencia = new Persistencia_Juego();

    //Etiqueta para conectar Juegoview con Controller (@FXML)
    @FXML

    //Inicializamos el juego, es como el arranque de todo
    public void initialize() {

        // Se meten los tres niveles en el combo
        cmbNivel.getItems().addAll(Nivel.values());
    }

    //botón de la Nueva partida
    @FXML
    public void onNuevaPartida() {

        // Leemos el nivel
        Nivel nivel = cmbNivel.getValue();

        // Se salió ya que no hay nivel,
        if (nivel == null) {
            lblMensaje.setText("Primero eliges un nivel.");
            return;
        }

        // creamos la partida nueva
        partida = new Partida(nivel);

        // Creamos el tablero y mostrar el estado
        dibujarTablero();
        actualizarVista();
        lblMensaje.setText("Selecciona el primer bloque.");
    }

    @FXML
    public void onGuardarPartida() {

        // si no hay partida o no está lista para guardar
        if (partida == null || !partida.puedeGuardarse()) {
            return;
        }

        try {
            persistencia.guargarJuego(partida);      // puede fallar
            lblMensaje.setText("Partida guardada.");  // solo si salió bien
        } catch (IOException e) {
            lblMensaje.setText("No se pudo guardar la partida.");
        }
    }

    @FXML
    public void onContinuarPartida() {

        // salida temprana: no hay archivo
        if (!persistencia.hayPartidaGuardada()) {
            lblMensaje.setText("No hay una partida guardada.");
            return;
        }

        try {
            Partida cargada = persistencia.cargarJuego();   // si falla, no se pierde la actual
            partida = cargada;

            cmbNivel.setValue(partida.getNivel());
            dibujarTablero();
            actualizarVista();
            lblMensaje.setText("Partida recuperada. Selecciona el primer bloque.");

        } catch (IOException e) {
            lblMensaje.setText("El archivo guardado no es válido. Inicia una partida nueva.");
        } catch (ClassNotFoundException e) {
            lblMensaje.setText("No se pudo leer la partida guardada. Inicia una partida nueva.");
        }
    }

    // creamos un botón por bloque y lo pone en su fila y columna
    private void dibujarTablero() {

        // 9. borrar lo anterior: botones viejos y filas/columnas de ejemplo
        gridTablero.getChildren().clear();
        gridTablero.getColumnConstraints().clear();
        gridTablero.getRowConstraints().clear();
        botones.clear();

        int columnas = partida.getNivel().getColumnas();
        int total = partida.getNivel().getTotalBloques();

        for (int posicion = 0; posicion < total; posicion++) {


            Button boton = new Button();
            boton.setPrefSize(70, 70);
            boton.setStyle("-fx-font-size: 24px;");

            int pos = posicion;
            //Se hace clic , se juega el turno con esa posición
            boton.setOnAction(evento -> onClicBloque(pos));


            int fila = posicion / columnas;
            int columna = posicion % columnas;

            //poner en el grid y guardarlo en la lista
            gridTablero.add(boton, columna, fila);
            botones.add(boton);
        }
    }

    private void onClicBloque(int posicion) {

        // 4. el modelo juega el turno y dice si el clic contó
        boolean conto = partida.seleccionarBloque(posicion);

        // 5. salida temprana: clic ignorado (pausa, repetido o ya emparejado)
        if (!conto) {
            return;
        }

        // 6. mostrar cómo quedó el tablero
        actualizarVista();

        // 7. ¿terminó la partida?
        if (partida.estaTerminada()) {
            lblMensaje.setText("¡Felicitaciones! Encontraste todas las parejas en "
                    + partida.getIntentosJuego() + " intentos.");
            return;
        }

        // 8. según el estado del turno, mensaje y (si hace falta) pausa
        if (partida.getEstado() == EstadoTurno.EN_PAUSA) {

            lblMensaje.setText("No coinciden...");

            // 9. esperar 1 segundo y luego ocultar los dos bloques
            PauseTransition pausa = new PauseTransition(Duration.seconds(1));
            pausa.setOnFinished(evento -> {
                partida.terminarPausa();
                actualizarVista();
                lblMensaje.setText("Selecciona el primer bloque.");
            });
            pausa.play();

        } else if (partida.getEstado() == EstadoTurno.ESPERANDO_SEGUNDO_BLOQUE) {
            lblMensaje.setText("Selecciona el segundo bloque.");
        } else {
            lblMensaje.setText("¡Pareja encontrada! Selecciona el primer bloque.");
        }
    }

    //copiar el estado del modelo a la pantalla
    private void actualizarVista() {

        // 14. cada botón muestra su símbolo solo si el modelo dice que es visible
        for (int i = 0; i < botones.size(); i++) {
            Button boton = botones.get(i);

            if (partida.estaVisible(i)) {
                boton.setText(partida.getBloques().get(i).getSimbolo());
            } else {
                boton.setText("?");
            }
        }

        //se etiquetan el estado
        lblNivel.setText("Nivel actual · " + partida.getNivel());
        lblIntentos.setText("Intentos · " + partida.getIntentosJuego());
        lblParejas.setText("Parejas · " + partida.getParejasEncontradas()
                + " de " + partida.getNivel().getTotalParejas());

        // 16. Guardar solo se habilita si el modelo lo permite
        btnGuardarPartida.setDisable(!partida.puedeGuardarse());
    }

}

