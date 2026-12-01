package edu.fiuba.algo3.modelo.observador;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.TipoCasilla;

public interface PantallaTablero {
    void mostrarTerreno(Posicion posicion, TipoCasilla tipo);
    void mostrarMech(Posicion posicion, String nombre, int vida);
    void mostrarVek(Posicion posicion, String nombre, int vida);
    void mostrarContaminacion(Posicion posicion);
    void mostrarEmergencia(Posicion posicion);
}
