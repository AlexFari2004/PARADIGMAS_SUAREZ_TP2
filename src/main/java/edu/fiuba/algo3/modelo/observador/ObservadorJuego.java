package edu.fiuba.algo3.modelo.observador;

public interface ObservadorJuego {
    void finalizoFaseVek();

    void finalizoFaseJugador();

    void finalizoFaseResolucion();

    void finalizoFaseEmergencia();

    void actualizar(Victoria victoria);

    void actualizar(Derrota derrota);
}

