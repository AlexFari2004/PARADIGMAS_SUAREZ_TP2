package edu.fiuba.algo3.entrega_4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;

import edu.fiuba.algo3.modelo.ataque.SinEfecto;
import edu.fiuba.algo3.modelo.mech.MechLaser;
import edu.fiuba.algo3.modelo.mech.Laser;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.vek.VekSaltador;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class MechLaserTest {
    
    private Tablero tablero;

    @BeforeEach
    void setUp() {
        tablero = new Tablero();
    }

    @Test
    public void testLaserCausa2DeDanioAUnidadesAdyacentesMismaDireccion() {
        Laser Laser = new Laser(2, new SinEfecto());
        MechLaser mech = new MechLaser(Laser);
        VekSaltador vek1 = new VekSaltador();
        VekSaltador vek2 = new VekSaltador();
        VekSaltador vek3 = new VekSaltador();

        Posicion posMech = new Posicion(0, 7);
        Posicion posVek1 = new Posicion(0, 6);
        Posicion posVek2 = new Posicion(0, 5);
        Posicion posVek3 = new Posicion(0,2);

        //hola

        tablero.colocar(mech, posMech);
        tablero.colocar(vek1, posVek1);
        tablero.colocar(vek2, posVek2);
        tablero.colocar(vek3, posVek3);

        mech.atacar(posVek1, tablero);

        assertEquals(0, vek1.obtenerVida());
        assertEquals(0, vek2.obtenerVida());
        assertEquals(2, vek3.obtenerVida());
    }
}
