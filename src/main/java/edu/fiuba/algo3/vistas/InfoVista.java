package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.Observador;
import edu.fiuba.algo3.modelo.mech.Mech;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Observer;

public class InfoVista extends VBox implements Observador {

    private final TextArea anuncios;
    private final Juego juego;
    private final Label jugador;
    private final Label estadoActual;
    private final Label turno;
    private final Label energia;
    private final VBox contenedorMechs;
    private int eventosMostrados = 0;

    public InfoVista(Juego juego) {
        super(12);
        this.juego = juego;
        Label titulo = new Label("INFORMACIÓN DE PARTIDA");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.jugador = new Label("Jugador: Jugador");
        this.jugador.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2C3E50;");

        this.estadoActual = new Label("Estado: Selecciona un Mech");
        this.estadoActual.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1A5276;");
        this.estadoActual.setWrapText(true);

        this.turno = new Label();
        this.energia = new Label();

        Label tituloMechs = new Label("MECHS");
        tituloMechs.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.contenedorMechs = new VBox(6);
        this.contenedorMechs.setAlignment(Pos.CENTER);

        Label tituloRegistro = new Label("Anuncios de la partida");
        tituloRegistro.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        this.anuncios = new TextArea();
        anuncios.setEditable(false);
        anuncios.setWrapText(true);

        VBox.setVgrow(anuncios, Priority.ALWAYS);

        setAlignment(Pos.CENTER);
        setPrefSize(598, 450);
        setStyle("-fx-background-color: #DADADA; -fx-padding: 20;");

        getChildren().addAll(
                titulo, jugador, estadoActual , turno , energia, tituloMechs, contenedorMechs
                , tituloRegistro, anuncios
        );
        this.juego.agregarObservador(this);
        actualizar();
    }

    public void setNombreJugador(String nombreJugador) {
        if (nombreJugador != null && !nombreJugador.isBlank()) {
            this.jugador.setText("Jugador: " + nombreJugador);
        }
    }

    public void mostrarEstado(String estado) {
        this.estadoActual.setText("Estado: " + estado);
    }

    public void agregarAnuncio(String mensaje) {
        this.anuncios.appendText(mensaje + "\n");
    }

    @Override
    public void actualizar() {
        turno.setText("Turno: " + juego.obtenerTurnoActual() + " / " + juego.obtenerTurnosTotales());
        energia.setText("Energía: " + juego.obtenerEnergiaActual());

        contenedorMechs.getChildren().clear();
        int numeroMech = 1;
        for (Mech mech : juego.obtenerMechsVivos()) {
            contenedorMechs.getChildren().add(
                    new Label("Mech " + numeroMech + " - Vida: " + mech.obtenerVida())
            );
            numeroMech++;
        }
        List<String> eventos = juego.obtenerEventosRegistrados();
        while (eventosMostrados < eventos.size()) {
            agregarAnuncio(eventos.get(eventosMostrados));
            eventosMostrados++;
        }

        if (juego.gano()) {
            mostrarEstado("VICTORIA.");
        } else if (juego.perdio()) {
            mostrarEstado("DERROTA");
        }
    }
}