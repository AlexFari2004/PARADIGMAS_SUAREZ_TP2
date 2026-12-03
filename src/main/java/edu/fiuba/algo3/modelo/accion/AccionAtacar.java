package edu.fiuba.algo3.modelo.accion;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.tablero.Posicion;

public class AccionAtacar implements AccionJuego{
    private final Posicion origen;
    private final Posicion objetivo;

    public AccionAtacar(Posicion origen, Posicion objetivo) {
        this.origen = origen;
        this.objetivo = objetivo;
    }

    @Override
    public void ejecutar(Juego juego) {
        juego.atacarDesde(origen, objetivo);
    }

}
