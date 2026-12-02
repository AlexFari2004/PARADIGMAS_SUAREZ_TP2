package edu.fiuba.algo3.modelo.accion;

public interface AccionJugador {
    void mover(AccionMover accion);

    void atacar(AccionAtacar accion);

    void deshacer(AccionDeshacer accion);
}
