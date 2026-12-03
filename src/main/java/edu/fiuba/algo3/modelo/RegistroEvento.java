package edu.fiuba.algo3.modelo;

import edu.fiuba.algo3.modelo.tablero.Posicion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroEvento {
    private final List<String> eventos = new ArrayList<>();

    public void registrar(String mensaje) {
        if (mensaje != null && !mensaje.isBlank()) {
            eventos.add(mensaje);
        }
    }

    public List<String> obtenerEventos() {
        return Collections.unmodifiableList(eventos);
    }

    public void limpiar() {
        eventos.clear();
    }
    public void registrarMovimientoMech( Posicion origen, Posicion destino) {
        registrar( "Mech se movio de " + formatear(origen) + " a " + formatear(destino) + ".");
    }

    public void registrarAtaqueMech( Posicion origen, Posicion objetivo) {
        registrar( "Mech ataco desde " + formatear(origen) + " hacia " + formatear(objetivo) + ".");
    }

    public void registrarDeshacerMech(Posicion posicion) {
        registrar("Movimiento deshecho en " + formatear(posicion) + ".");
    }

    public void registrarMovimientoVek(Posicion origen, Posicion destino) {
        registrar( "Vek avanzo de " + formatear(origen) + " a " + formatear(destino) + ".");
    }

    public void registrarIntencionVek(Posicion origen, Posicion objetivo) {
        registrar("Vek en " + formatear(origen) + " apunta a " + formatear(objetivo) + ".");
    }

    private String formatear(Posicion p) {
        return "(" + p.getFila() + "," + p.getColumna() + ")";
    }

}



