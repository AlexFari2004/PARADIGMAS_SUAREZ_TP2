package edu.fiuba.algo3.modelo.accion;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.tablero.Posicion;

public class AccionDeshacer implements AccionJuego{
    private final Posicion posicionMech;

    public AccionDeshacer(Posicion posicionMech) {
        this.posicionMech = posicionMech;
    }

    @Override
    public void ejecutar(Juego juego) {
        juego.deshacerMovimientoDe(posicionMech);
    }
}
