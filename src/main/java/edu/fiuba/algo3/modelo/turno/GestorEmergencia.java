package edu.fiuba.algo3.modelo.turno;

import edu.fiuba.algo3.modelo.RegistroEvento;
import edu.fiuba.algo3.modelo.ataque.RegistroAtaque;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.vek.VekAvispon;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class GestorEmergencia {
    private final Queue<Emergencia> colaEmergencias;
    private final RegistroEvento registro;
    private Emergencia emergenciaActual;


    public GestorEmergencia(List<Emergencia> emergenciasPredefinidas) {
        this(emergenciasPredefinidas, new RegistroEvento());
    }
    public GestorEmergencia(List<Emergencia> emergenciasPredefinidas, RegistroEvento registro) {
        this.colaEmergencias = new ArrayDeque<>(emergenciasPredefinidas);
        this.registro = registro;
    }


    public void marcarProximaEmergencia() {
        this.emergenciaActual = colaEmergencias.poll();
    }

    public Emergencia obtenerEmergenciaActual() {
        return emergenciaActual;
    }

    public void resolverEmergencia(Tablero tablero) {
        if (emergenciaActual == null) {
            return;
        }
        emergenciaActual.emerger(tablero);
        registro.registrar("Vek emergido.");
        emergenciaActual = null;
    }
}
