package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.accion.AccionJuego;
import edu.fiuba.algo3.modelo.ataque.RegistroAtaque;
import edu.fiuba.algo3.modelo.mech.*;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.turno.Fase;
import edu.fiuba.algo3.modelo.turno.GestorEmergencia;
import edu.fiuba.algo3.modelo.turno.FabricaFase;
import edu.fiuba.algo3.modelo.turno.ControladorTurno;
import edu.fiuba.algo3.modelo.turno.Emergencia;
import edu.fiuba.algo3.modelo.vek.*;
import edu.fiuba.algo3.modelo.ataque.SinEfecto;
import edu.fiuba.algo3.modelo.mech.Mech;

import java.util.ArrayList;
import java.util.List;

public class Juego implements  Observable {

    private static final int CANTIDAD_MECHS = 3;
    private static final int TURNOS_MISION = 5;

    private final RedElectrica redElectrica;
    private final ControladorTurno controladorTurno;
    private final Tablero tablero;
    private final CondicionVictoria condicionVictoria;
    private final CondicionDerrota condicionDerrota;

    private final List<Observador> observadores = new ArrayList<>();
    private final RegistroEvento registro = new RegistroEvento();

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
        RegistroAtaque registrado = new RegistroAtaque(registro);

        GestorEmergencia gestorEmergencia =
                new GestorEmergencia(emergenciasPredefinidas, registro);

        FabricaFase fabricaFase =
                new FabricaFase(tablero, gestorEmergencia, registrado, vekIA);

        this.controladorTurno =
                new ControladorTurno(fabricaFase, condicionVictoria);
        this.controladorTurno.avanzarHastaTurnoJugador();
    }

    public static Juego inicializarPartida() {
        List<Mech> mechsIniciales = List.of(
                new MechCanion(new Canion(1, new SinEfecto())),
                new MechDeArtilleria(new Artilleria(1, new SinEfecto())),
                new MechCombate(new Punio(1, new SinEfecto()))
        );

        List<Posicion> posicionesIniciales = List.of(
                new Posicion(2, 3),
                new Posicion(3, 1),
                new Posicion(6, 3)
        );

        List<Emergencia> emergenciasIniciales = List.of(
                new Emergencia(new VekAvispon(), new Posicion(3, 3)),
                new Emergencia(new VekLuciernaga(), new Posicion(1, 6)),
                new Emergencia(new VekSaltador(), new Posicion(4, 4))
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
        notificarObservadores();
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

    public boolean hayMechEn(Posicion posicion) {
        return tablero.hayMechEn(posicion);
    }

    public boolean puedeMover(Posicion posicion) {
        return !terminoPartida() && controladorTurno.esTurnoJugador() && tablero.puedeMoverMechEn(posicion);
    }

    public boolean puedeAtacar(Posicion posicion) {
        return !terminoPartida() && controladorTurno.esTurnoJugador() && tablero.puedeAtacarMechEn(posicion);
    }

    public boolean puedeDeshacer(Posicion posicion) {
        return !terminoPartida() && controladorTurno.esTurnoJugador() && tablero.puedeDeshacerMechEn(posicion);
    }

    public void agregarObservador(Observador observador) {
        observadores.add(observador);
    }

    public void notificarObservadores() {
        for (Observador observador : observadores) {
            observador.actualizar();
        }
    }
    public void ejecutar(AccionJuego accion) {
        if (terminoPartida()) {
            return;
        }
        accion.ejecutar(this);
        notificarObservadores();
    }

    public int obtenerTurnosTotales() {
        return TURNOS_MISION;
    }

    public int obtenerEnergiaActual() {
        return redElectrica.obtenerEnergia();
    }

    public List<Mech> obtenerMechsVivos() {
        return tablero.obtenerMechsVivos();
    }

    public void moverMech(Posicion origen, Posicion destino) {
        tablero.moverMech(origen, destino);
        registro.registrarMovimientoMech(origen, destino);
    }

    public void atacarDesde(Posicion origen, Posicion objetivo) {
        tablero.atacarDesde(origen, objetivo);
        registro.registrarAtaqueMech( origen, objetivo);
    }

    public void deshacerMovimientoDe(Posicion posicionMech) {
        tablero.deshacerMovimientoDe(posicionMech);
        registro.registrarDeshacerMech(posicionMech);
    }
    public boolean esMovimientoValido(Posicion origen, Posicion destino) {
        return puedeMover(origen) && tablero.esMovimientoValido(origen, destino);
    }

    public boolean esAtaqueValido(Posicion origen, Posicion objetivo) {
        return puedeAtacar(origen) && tablero.esAtaqueValido(origen, objetivo);
    }

    public void terminarTurnoJugador() {
        if (terminoPartida()) {
            return;
        }
        controladorTurno.ejecutarFaseActual();
        controladorTurno.avanzarHastaTurnoJugador();

        tablero.notificarObservadores();
        notificarObservadores();
    }

    public List<String> obtenerEventosRegistrados() {
        return registro.obtenerEventos();
    }

}

