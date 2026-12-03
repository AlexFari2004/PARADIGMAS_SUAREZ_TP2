package edu.fiuba.algo3.modelo.mech;

import edu.fiuba.algo3.modelo.errores.AccionNoPermitidaException;

import java.util.*;

public class AccionesDisponibles {
    private final Map<Accion, Integer> permitidas = new EnumMap<>(Accion.class);
    private final Map<Accion, Integer> restantes = new EnumMap<>(Accion.class);
    private final Map<Accion, Set<Accion>> bloqueos = new EnumMap<>(Accion.class);

    public AccionesDisponibles() {
    }

    public void permitirAccion(Accion accion, int cantidad) {
        permitidas.put(accion, cantidad);
        restantes.put(accion, cantidad);
    }

    public void bloquear(Accion causante, Collection<Accion> bloqueadas) {
        bloqueos.put(causante, EnumSet.copyOf(bloqueadas));
    }

    public void ejecutar(Accion accion, Runnable operacion) throws AccionNoPermitidaException {
        validar(accion);
        operacion.run();
        consumirAccion(accion);
    }

    private void consumirAccion(Accion accion) {
        restantes.merge(accion, -1, Integer::sum);
        bloqueos.getOrDefault(accion, Set.of())
                .forEach(bloqueada -> restantes.put(bloqueada, 0));
    }

    private void validar(Accion accion) throws AccionNoPermitidaException {
        if (!estaDisponible(accion)) {
            throw new AccionNoPermitidaException(accion);
        }
    }

    public void reestablecerAccion(Accion accion) {
        restantes.put(accion, permitidas.get(accion));
    }

    public void reestablecerAcciones() {
        restantes.putAll(permitidas);
    }

    public boolean estaDisponible(Accion accion) {
        return restantes.getOrDefault(accion, 0) > 0;
    }

}