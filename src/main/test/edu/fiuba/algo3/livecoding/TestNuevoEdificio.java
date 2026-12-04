package edu.fiuba.algo3.livecoding;

import edu.fiuba.algo3.modelo.RedElectrica;
import edu.fiuba.algo3.modelo.tablero.*;
import org.junit.jupiter.api.Test;

import static edu.fiuba.algo3.modelo.tablero.TipoCasilla.*;
import static edu.fiuba.algo3.modelo.tablero.TipoCasilla.ACIDO;
import static edu.fiuba.algo3.modelo.tablero.TipoCasilla.AGUA;
import static edu.fiuba.algo3.modelo.tablero.TipoCasilla.EDIFICIO;
import static edu.fiuba.algo3.modelo.tablero.TipoCasilla.MONTANIA;
import static edu.fiuba.algo3.modelo.tablero.TipoCasilla.SUELO;
import static junit.framework.Assert.assertFalse;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TestNuevoEdificio {
    private static final TipoCasilla[][] tablero_nuevo = {
            {SUELO, AGUA, SUELO, MONTANIA, SUELO, SUELO, SUELO, SUELO},
            {SUELO, SUELO, SUELO, SUELO, SUELO, EDIFICIO, SUELO, SUELO},
            {SUELO, SUELO, ACIDO, SUELO, AGUA, AGUA, SUELO, SUELO},
            {AGUA, NUEVOEDIFICIO, SUELO, SUELO, SUELO, SUELO, ACIDO, SUELO},
            {SUELO, SUELO, MONTANIA, SUELO, SUELO, SUELO, SUELO, MONTANIA},
            {SUELO, AGUA, SUELO, EDIFICIO, EDIFICIO, SUELO, SUELO, SUELO},
            {EDIFICIO, SUELO, AGUA, SUELO, SUELO, AGUA, SUELO, EDIFICIO},
            {ACIDO, EDIFICIO, SUELO, ACIDO, SUELO, SUELO, EDIFICIO, EDIFICIO}

    };

    @Test
    public void UnNuevoEdificioAlRecibirDanioNoSeDestruyeYCosumeRedElectrica() {

        Tablero tablero = new Tablero(tablero_nuevo, new RedElectrica());
        Posicion posicionEdificio = new Posicion(3,1);

        Casilla edificio = tablero.obtenerCasilla(posicionEdificio);

        edificio.recibirDanio(1,tablero, posicionEdificio);


        assertEquals(tablero.obtenerCasilla(posicionEdificio).getTipo(), NUEVOEDIFICIO);
        assertEquals(tablero.obtenerEnergiaRedElectrica(),4);


    }

    @Test
    public void UnNuevoEdificioAlRecibirTresDanioSeVuelveUnObstaculo() {
        Tablero tablero = new Tablero(tablero_nuevo, new RedElectrica());
        Posicion posicionEdificio = new Posicion(3,1);

        Casilla edificio = tablero.obtenerCasilla(posicionEdificio);

        edificio.recibirDanio(1,tablero, posicionEdificio);
        edificio.recibirDanio(1,tablero, posicionEdificio);
        edificio.recibirDanio(1,tablero, posicionEdificio);

        assertEquals(tablero.obtenerCasilla(posicionEdificio).getTipo(), MONTANIA);
        assertTrue(edificio.detieneAtaque());
        assertEquals(tablero.obtenerEnergiaRedElectrica(),2);
    }

    @Test
    void edificioNuevoNoPuedeSerOcupadoYDetieneDisparos() {
        NuevoEdificio edificio = new NuevoEdificio();

        assertEquals(TipoCasilla.NUEVOEDIFICIO, edificio.getTipo());
        assertFalse(edificio.puedeSerOcupada());
        assertTrue(edificio.detieneAtaque());
    }


}
