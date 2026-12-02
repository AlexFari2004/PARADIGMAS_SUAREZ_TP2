package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.vistas.RegistrarJugadorVista;
import java.util.Optional;

public class RegistrarJugadorControlador {

    private static final int MAX_NOMBRE = 15;

    private final RegistrarJugadorVista vista;
    private Optional<String> nombreJugador = Optional.empty();

    public RegistrarJugadorControlador(RegistrarJugadorVista vista) {
        this.vista = vista;
        this.vista.alConfirmarNombre(this::confirmarNombre);
    }

    private void confirmarNombre() {
        String nombre = vista.obtenerNombre().trim();

        if (esValido(nombre)) {
            nombreJugador = Optional.of(nombre);
            vista.cerrar();
        } else {
            vista.mostrarError("Ingrese un nombre válido (máximo " + MAX_NOMBRE + " caracteres).");
        }
    }

    private boolean esValido(String nombre) {
        return !nombre.isBlank() && nombre.length() <= MAX_NOMBRE;
    }

    public Optional<String> obtenerNombreJugador() {
        return nombreJugador;
    }
}
