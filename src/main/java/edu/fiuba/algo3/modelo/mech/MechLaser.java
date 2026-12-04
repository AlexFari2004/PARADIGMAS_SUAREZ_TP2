package edu.fiuba.algo3.modelo.mech;

import edu.fiuba.algo3.modelo.movimiento.MovimientoMech;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class MechLaser extends Mech{
    private final Laser laser;

    public MechLaser(Laser laser){
        super(3, new MovimientoMech());
        this.laser = laser;
    }

    @Override
    protected void ejecutarAtaque(Posicion destino, Tablero tablero) {
        laser.atacar(this.posicion, destino, tablero);
    }

    @Override
    protected boolean validarAlcanceAtaque(Posicion objetivo, Tablero tablero) {
        return ( this.posicion.getFila() == objetivo.getFila() || this.posicion.getColumna() == objetivo.getColumna());
    }
}
