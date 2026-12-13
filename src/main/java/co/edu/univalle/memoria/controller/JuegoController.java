package co.edu.univalle.memoria.controller;

import co.edu.univalle.memoria.model.Nivel;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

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

    //Etiqueta para conectar Juegoview con Controller (@FXML)
    @FXML
    public void initialize() {

        // Se meten los tres niveles en el combo
        cmbNivel.getItems().addAll(Nivel.values());
    }

}