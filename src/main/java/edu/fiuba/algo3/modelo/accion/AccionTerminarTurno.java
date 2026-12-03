package edu.fiuba.algo3.modelo.accion;

import edu.fiuba.algo3.modelo.Juego;

public class AccionTerminarTurno implements AccionJuego{
    @Override
    public void ejecutar(Juego juego) {
        juego.terminarTurnoJugador();
    }
}
