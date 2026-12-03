package edu.fiuba.algo3.unitario;

import edu.fiuba.algo3.modelo.ataque.EfectoEmpuje;
import edu.fiuba.algo3.modelo.mech.MechCombate;
import edu.fiuba.algo3.modelo.mech.Punio;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.vek.VekSaltador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestPunio {
    @Test
    public void punioAtacaUnidadNoAdyacenteDebeLanzarError() {
        Tablero tablero = new Tablero();
        Punio punio = new Punio(2,new EfectoEmpuje());

        MechCombate mech = new MechCombate(punio);
        VekSaltador vek = new VekSaltador();

        Posicion posicionMech = new Posicion(3, 2);
        Posicion posicionVek = new Posicion(3, 4);

        tablero.colocar(mech, posicionMech);
        tablero.colocar(vek, posicionVek);

        assertThrows(IllegalArgumentException.class, () -> {
            mech.atacar(posicionVek, tablero);
        });
    }

    @Test
    public void punioAtacaHaciaFueraDelTAbleroDebeLanzarError() {
        Tablero tablero = new Tablero();
        Punio punio = new Punio(2,new EfectoEmpuje());

        MechCombate mech = new MechCombate(punio);


        Posicion posicionMech = new Posicion(0, 0);
        Posicion posicionFueraDelTAblero = new Posicion(0, -1);

        tablero.colocar(mech, posicionMech);


        assertThrows(IllegalArgumentException.class, () -> {
            mech.atacar(posicionFueraDelTAblero, tablero);
        });
    }
}
