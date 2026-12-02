package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.ataque.RegistroAtaque;
import edu.fiuba.algo3.modelo.mech.Mech;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.turno.Fase;
import edu.fiuba.algo3.modelo.turno.GestorEmergencia;
import edu.fiuba.algo3.modelo.turno.FabricaFase;
import edu.fiuba.algo3.modelo.turno.ControladorTurno;
import edu.fiuba.algo3.modelo.turno.Emergencia;
import edu.fiuba.algo3.modelo.vek.CriterioMenorFila;
import edu.fiuba.algo3.modelo.vek.VekIA;
import edu.fiuba.algo3.modelo.ataque.SinEfecto;
import edu.fiuba.algo3.modelo.mech.Canion;
import edu.fiuba.algo3.modelo.mech.Mech;
import edu.fiuba.algo3.modelo.mech.MechCanion;
import edu.fiuba.algo3.modelo.vek.VekAvispon;

import java.util.List;

public class Juego {

    private static final int CANTIDAD_MECHS = 3;
    private static final int TURNOS_MISION = 5;

    private final RedElectrica redElectrica;
    private final ControladorTurno controladorTurno;
    private final Tablero tablero;
    private final CondicionVictoria condicionVictoria;
    private final CondicionDerrota condicionDerrota;

    public Juego(
            List<Mech> mechsElegidos,
            List<Posicion> posicionesIniciales,
            List<Emergencia> emergenciasPredefinidas) {

        if (mechsElegidos == null || mechsElegidos.size() != CANTIDAD_MECHS
                || posicionesIniciales == null
                || posicionesIniciales.size() != CANTIDAD_MECHS) {

            throw new IllegalArgumentException(
                    "Se requieren exactamente 3 Mechs y 3 posiciones iniciales.");
        }

        this.redElectrica = new RedElectrica();
        this.tablero = new Tablero(redElectrica);
        this.condicionVictoria = new CondicionVictoria(TURNOS_MISION);
        this.condicionDerrota = new CondicionDerrota();

        for (int i = 0; i < CANTIDAD_MECHS; i++) {
            tablero.colocar(mechsElegidos.get(i), posicionesIniciales.get(i));
        }

        VekIA vekIA = new VekIA(new CriterioMenorFila());
        RegistroAtaque registrado = new RegistroAtaque();

        GestorEmergencia gestorEmergencia =
                new GestorEmergencia(emergenciasPredefinidas);

        FabricaFase fabricaFase =
                new FabricaFase(tablero, gestorEmergencia, registrado, vekIA);

        this.controladorTurno =
                new ControladorTurno(fabricaFase, condicionVictoria);
    }

    public static Juego inicializarPartida() {
        List<Mech> mechsIniciales = List.of(
                new MechCanion(new Canion(1, new SinEfecto())),
                new MechCanion(new Canion(1, new SinEfecto())),
                new MechCanion(new Canion(1, new SinEfecto()))
        );

        List<Posicion> posicionesIniciales = List.of(
                new Posicion(2, 2),
                new Posicion(3, 1),
                new Posicion(4, 2)
        );

        List<Emergencia> emergenciasIniciales = List.of(
                new Emergencia(new VekAvispon(), new Posicion(6, 5)),
                new Emergencia(new VekAvispon(), new Posicion(5, 6))
        );

        return new Juego(mechsIniciales, posicionesIniciales, emergenciasIniciales);
    }

    public Tablero obtenerTablero() {
        return tablero;
    }

    public RedElectrica obtenerRedElectrica() {
        return redElectrica;
    }

    public Fase obtenerFaseActual() {
        return controladorTurno.obtenerFaseActual();
    }

    public int obtenerTurnoActual() {
        return controladorTurno.obtenerTurnoActual();
    }

    public void avanzarFase() {
        if (terminoPartida()) {
            return;
        }

        controladorTurno.ejecutarFaseActual();
    }

    public boolean gano() {
        return !condicionDerrota.verificarResultado(tablero)
                && condicionVictoria.verificarResultado(tablero);
    }

    public boolean perdio() {
        return condicionDerrota.verificarResultado(tablero);
    }

    public boolean terminoPartida() {
        return gano() || perdio();
    }
}

