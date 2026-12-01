package edu.fiuba.algo3.modelo.observador;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Observadores implements ObservadorJuego {
    private final List<ObservadorJuego> observadores = new ArrayList<>();

    public void agregar(ObservadorJuego observador) {
        observadores.add(observador);
    }

    @Override
    public void finalizoFaseVek() {
        notificarATodos(ObservadorJuego::finalizoFaseVek);
    }

    @Override
    public void finalizoFaseJugador() {
        notificarATodos(ObservadorJuego::finalizoFaseJugador);
    }

    @Override
    public void finalizoFaseResolucion() {
        notificarATodos(ObservadorJuego::finalizoFaseResolucion);
    }

    @Override
    public void finalizoFaseEmergencia() {
        notificarATodos(ObservadorJuego::finalizoFaseEmergencia);
    }

    @Override
    public void actualizar(Victoria victoria) {
        notificarATodos(observador -> observador.actualizar(victoria));
    }

    @Override
    public void actualizar(Derrota derrota) {
        notificarATodos(observador -> observador.actualizar(derrota));
    }

    private void notificarATodos(Consumer<ObservadorJuego> aviso) {
        for (ObservadorJuego observador : observadores) {
            aviso.accept(observador);
        }
    }
}
