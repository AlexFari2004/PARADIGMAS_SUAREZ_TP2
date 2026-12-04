package edu.fiuba.algo3.modelo.ataque;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class AtaqueOrtogonal  extends AtaqueBase {
    @Override
    protected void validarAlcance(Posicion atacante, Posicion objetivo, Tablero tablero) {
        boolean mismaFila = atacante.getFila() == objetivo.getFila();
        boolean mismaColumna = atacante.getColumna() == objetivo.getColumna();
        if (!tablero.estaDentro(objetivo) || atacante.equals(objetivo) || (!mismaFila && !mismaColumna)) {
            throw new IllegalArgumentException("El objetivo debe estar en línea recta.");
        }
    }
    
    public List<Posicion> obtenerCasillasAfectadas(Posicion atacante, Direccion direccion, Tablero tablero) {
        return estimarCasillasAfectadas(atacante, atacante, direccion, tablero);
    }

    public List<Posicion> estimarCasillasAfectadas(Posicion origen, Posicion posicionAIgnorar,
                                           Direccion direccion, Tablero tablero) {
        Posicion actual = direccion.desplazarHacia(origen);
        List<Posicion> casillasAfectadas = new ArrayList<>();
        while (tablero.estaDentro(actual)) {
            if (!actual.equals(posicionAIgnorar) && tablero.obtenerCasilla(actual).detieneAtaque()) {
                return casillasAfectadas;
            }
            actual = direccion.desplazarHacia(actual);
            casillasAfectadas.add(actual);
        }
        return casillasAfectadas;
    }

    @Override
    public Posicion obtenerCasillaAfectada(Posicion atacante, Direccion direccion, Tablero tablero) {
        throw new UnsupportedOperationException(
                "El ataque ortogonal requiere una casillas al objetivo específico.");
    }
}
