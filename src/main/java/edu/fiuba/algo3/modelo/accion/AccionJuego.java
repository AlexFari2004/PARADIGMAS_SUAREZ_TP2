package edu.fiuba.algo3.modelo.accion;

import edu.fiuba.algo3.modelo.Juego;

public interface AccionJuego {
    void ejecutarEn(AccionJuegoDisponible acciones, Juego juego);
}
