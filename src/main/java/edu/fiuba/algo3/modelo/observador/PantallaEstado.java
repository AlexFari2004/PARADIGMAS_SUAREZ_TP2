package edu.fiuba.algo3.modelo.observador;

public interface PantallaEstado {
    void mostrarRedElectrica(int energia);
    void mostrarTurno(int actual, int total);
}
