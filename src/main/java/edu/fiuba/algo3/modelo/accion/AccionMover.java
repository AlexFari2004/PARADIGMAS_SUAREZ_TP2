package edu.fiuba.algo3.modelo.accion;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.accion.AccionJuego;
import edu.fiuba.algo3.modelo.tablero.Posicion;

public class AccionMover implements AccionJuego {
    private final Posicion origen;
    private final Posicion destino;

    public AccionMover(Posicion origen, Posicion destino) {
        this.origen = origen;
        this.destino = destino;
    }

    @Override
    public void ejecutar(Juego juego) {
        juego.moverMech(origen, destino);
    }

}
