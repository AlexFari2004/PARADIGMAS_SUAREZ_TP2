package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.JuegoControlador;
import edu.fiuba.algo3.controllers.RegistrarJugadorControlador;
import edu.fiuba.algo3.modelo.Juego;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Optional;

public class GestorDeEscenas {

    private static final int ANCHO = 1366;
    private static final int ALTO = 768;

    private final Stage ventanaPrincipal;

    public GestorDeEscenas(Stage ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
    }

    public Optional<String> solicitarNombreJugador() {
        RegistrarJugadorVista vistaNombre = new RegistrarJugadorVista(ventanaPrincipal);
        RegistrarJugadorControlador controlador = new RegistrarJugadorControlador(vistaNombre);
        vistaNombre.mostrarVentanaRegistro();
        return controlador.obtenerNombreJugador();
    }

    public void mostrarJuego(Juego juego, String nombreJugador) {
        JuegoVista juegoVista = new JuegoVista(juego);
        juegoVista.getInfoVista().setNombreJugador(nombreJugador);
        new JuegoControlador(juego, juegoVista, ventanaPrincipal);
        Scene escenaJuego = new Scene(juegoVista, ANCHO, ALTO);
        ventanaPrincipal.setScene(escenaJuego);
    }
}
