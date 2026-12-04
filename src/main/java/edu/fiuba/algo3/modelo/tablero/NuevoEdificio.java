package edu.fiuba.algo3.modelo.tablero;

public class NuevoEdificio extends Casilla{

    private static final int DANIO_RED_POR_DESTRUCCION = 1;
    private static final int DANIO_MAXIMO_RECIBIDO = 3;
    private int danio_recibido = 0;

    @Override
    public void recibirDanio(int danio, Tablero tablero, Posicion posicion) {
        danio_recibido = danio_recibido + danio;
        if (danio_recibido >= DANIO_MAXIMO_RECIBIDO ) {
            tablero.reemplazarCasilla(posicion, TipoCasilla.MONTANIA.crearCasilla());

        }
        tablero.consumirRedElectrica(DANIO_RED_POR_DESTRUCCION);
    }

    @Override
    public boolean puedeSerOcupada() {
        return false;
    }

    @Override
    public boolean detieneAtaque() {
        return true;
    }

    @Override
    public TipoCasilla getTipo() {
        return TipoCasilla.NUEVOEDIFICIO;
    }
}
