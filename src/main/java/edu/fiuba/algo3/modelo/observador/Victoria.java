package edu.fiuba.algo3.modelo.observador;

public record Victoria(int vekEliminados, int redElectricaFinal) implements resultado {
    @Override
    public void anunciarA(ObservadorJuego observador) {
        observador.actualizar(this);
    }
}
