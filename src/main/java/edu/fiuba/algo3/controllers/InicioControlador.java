package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.vistas.GestorDeEscenas;
import edu.fiuba.algo3.vistas.InicioVista;

public class InicioControlador {

    private final GestorDeEscenas gestorDeEscenas;

    public InicioControlador(InicioVista vista, GestorDeEscenas gestorDeEscenas) {
        this.gestorDeEscenas = gestorDeEscenas;
        vista.alJugar(this::iniciarFlujoPartida);
    }

    private void iniciarFlujoPartida() {
        gestorDeEscenas.solicitarNombreJugador().ifPresent(nombre -> {
            Juego juego = Juego.inicializarPartida();
            gestorDeEscenas.mostrarJuego(juego, nombre);
        });
    }
}