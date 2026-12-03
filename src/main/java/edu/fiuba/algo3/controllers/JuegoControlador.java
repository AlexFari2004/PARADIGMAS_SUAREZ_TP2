package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.accion.*;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.vistas.JuegoVista;
import edu.fiuba.algo3.vistas.SonidoJuego;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.Optional;
import java.util.function.Consumer;

public class JuegoControlador {

    private final Juego juego;
    private final JuegoVista vista;
    private final Stage stage;

    private Posicion posicionSeleccionada;
    private Consumer<Posicion> accionAlClickearTablero;
    private SonidoJuego sonido;

    public JuegoControlador(Juego juego, JuegoVista vista, Stage stage) {
        this.juego = juego;
        this.vista = vista;
        this.stage = stage;
        this.sonido = new SonidoJuego();
        seleccionarUnidad();
        configurarEventoHandler();
    }

    public void configurarEventoHandler() {
        vista.getBotonMover().setOnAction(e -> activarModoMover());
        vista.getBotonAtacar().setOnAction(e -> activarModoAtacar());
        vista.getBotonDeshacer().setOnAction(e -> handleDeshacer());
        vista.getBotonFinalizarTurno().setOnAction(e -> handleFinalizarTurno());

        vista.setOnCasillaClick(posicion -> accionAlClickearTablero.accept(posicion));

        stage.setOnCloseRequest(event -> {
            event.consume();
            handleSalirJuego();
        });
    }

    private void seleccionarUnidad() {
        this.posicionSeleccionada = null;
        this.accionAlClickearTablero = this::seleccionarUnidad;
        if (!juego.terminoPartida()) {
            vista.getInfoVista().mostrarEstado("Selecciona un Mech para actuar.");
        }
        actualizarEstadoBotones();
    }

    private void activarModoMover() {
        sonido.click();
        vista.getInfoVista().mostrarEstado("Modo Mover: selecciona una casilla libre dentro del rango.");
        this.accionAlClickearTablero = destino -> {
            if (intentarMover(posicionSeleccionada, destino)) {
                this.posicionSeleccionada = destino;
                this.accionAlClickearTablero = this::seleccionarUnidad;
                vista.getInfoVista().mostrarEstado("Mech movido. Puedes Atacar o Deshacer.");
                actualizarEstadoBotones();
            } else {
                seleccionarUnidad();
            }
        };
    }

    private void activarModoAtacar() {
        sonido.click();
        vista.getInfoVista().mostrarEstado("Modo Atacar: selecciona la casilla objetivo.");
        this.accionAlClickearTablero = objetivo -> {
            intentarAtacar(posicionSeleccionada, objetivo);
            seleccionarUnidad();
        };
    }

    private void seleccionarUnidad(Posicion posicion) {
        sonido.click();
        if (!juego.hayMechEn(posicion)) {
            mostrarAvisoUsuario("Selecciona una casilla que tenga uno de tus Mechs.");
            return;
        }
        this.posicionSeleccionada = posicion;
        vista.getInfoVista().mostrarEstado("Mech seleccionado. Elige Mover o Atacar.");
        actualizarEstadoBotones();
    }

    private boolean intentarMover(Posicion origen, Posicion destino) {
        if (!juego.esMovimientoValido(origen, destino)) {
            mostrarAvisoUsuario("No puedes mover el Mech a esa casilla.");
            return false;
        }
        ejecutarAccionSegura(new AccionMover(origen, destino));
        sonido.mechMover();
        return true;
    }

    private void intentarAtacar(Posicion origen, Posicion objetivo) {
        if (!juego.esAtaqueValido(origen, objetivo)) {
            mostrarAvisoUsuario("El objetivo está fuera de alcance o no es válido.");
            return;
        }
        ejecutarAccionSegura(new AccionAtacar(origen, objetivo));
        sonido.mechAtacar();
    }

    private void handleDeshacer() {
        ejecutarAccionSegura(new AccionDeshacer(posicionSeleccionada));
        seleccionarUnidad();
        sonido.click();
    }

    private void handleFinalizarTurno() {
        if (confirmarAccion("Finalizar turno", "¿Deseas terminar tu turno y dar paso a los enemigos?")) {
            ejecutarAccionSegura(new AccionTerminarTurno());
            seleccionarUnidad();
            sonido.click();
        }
    }

    private void handleSalirJuego() {
        if (confirmarAccion("Salir de la partida", "¿Estás seguro de que deseas abandonar la partida actual?")) {
            stage.close();
            sonido.click();
        }
    }

    private void ejecutarAccionSegura(AccionJuego accion) {
        try {
            juego.ejecutar(accion);
        } catch (RuntimeException e) {
            System.err.println("[Error interno]: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void actualizarEstadoBotones() {
        boolean hayMech = (posicionSeleccionada != null);

        vista.getBotonMover().setDisable(!hayMech || !juego.puedeMover(posicionSeleccionada));
        vista.getBotonAtacar().setDisable(!hayMech || !juego.puedeAtacar(posicionSeleccionada));
        vista.getBotonDeshacer().setDisable(!hayMech || !juego.puedeDeshacer(posicionSeleccionada));
        vista.getBotonFinalizarTurno().setDisable(juego.terminoPartida());
    }

    private void mostrarAvisoUsuario(String mensajeClaro) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(stage);
        alert.setTitle("Aviso");
        alert.setHeaderText(null);
        alert.setContentText(mensajeClaro);
        alert.showAndWait();
    }

    private boolean confirmarAccion(String titulo, String pregunta) {
        sonido.click();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initOwner(stage);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(pregunta);
        Optional<ButtonType> resultado = alert.showAndWait();
        return resultado.isPresent() && resultado.get() == ButtonType.OK;
    }
}