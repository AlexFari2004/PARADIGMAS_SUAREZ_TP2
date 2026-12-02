package edu.fiuba.algo3.vistas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class RegistrarJugadorVista {

    private final Stage stage;
    private final TextField nombreJugador;
    private final Button botonIniciarPartida;

    public RegistrarJugadorVista(Stage ventanaInicio) {

        this.stage = new Stage();

        this.stage.initModality(Modality.APPLICATION_MODAL);
        this.stage.initOwner(ventanaInicio);
        this.stage.setResizable(false);
        this.stage.setTitle("Ingresar nombre");

        VBox contenido = new VBox(20);
        contenido.setPadding(new Insets(20));
        contenido.setAlignment(Pos.CENTER);

        Label descripcion = new Label("Ingrese su nombre de jugador");

        this.nombreJugador = new TextField();
        nombreJugador.setPromptText("Nombre del jugador");

        this.botonIniciarPartida = new Button("Iniciar partida");

        botonIniciarPartida.setStyle(
                "-fx-font-size: 18px; " + "-fx-font-weight: bold; " +
                        "-fx-background-color: #A68BC8; " +
                        "-fx-padding: 5 20 5 20;"
        );

        contenido.getChildren().addAll(
                descripcion,
                nombreJugador,
                botonIniciarPartida
        );

        Scene escena = new Scene(contenido, 300, 150);
        stage.setScene(escena);
    }

    public void mostrarVentanaRegistro() {
        stage.showAndWait();
    }

    public void alConfirmarNombre(Runnable accion) {
        botonIniciarPartida.setOnAction(event -> accion.run());
    }

    public String obtenerNombre() {
        return nombreJugador.getText();
    }

    public void cerrar() {
        stage.close();
    }

    public void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.initOwner(stage);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}