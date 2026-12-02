package edu.fiuba.algo3.modelo.accion;

import java.util.function.Consumer;
import java.util.function.Supplier;


public interface AccionJuegoDisponible {
    void ejecutarAccionJugador(Consumer<AccionJugador> accion, Supplier<RuntimeException> excepcion);

}
