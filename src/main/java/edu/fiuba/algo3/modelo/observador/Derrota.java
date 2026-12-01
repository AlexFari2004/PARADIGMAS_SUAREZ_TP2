package edu.fiuba.algo3.modelo.observador;

public record Derrota() {
    @Override
    public void anunciarA(ObservadorJuego observador) {
        observador.actualizar(this);
    }
}
