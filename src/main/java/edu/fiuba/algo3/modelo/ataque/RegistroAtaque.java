package edu.fiuba.algo3.modelo.ataque;

import edu.fiuba.algo3.modelo.RegistroEvento;
import edu.fiuba.algo3.modelo.tablero.Tablero;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroAtaque {
    private final List<AtaqueAnunciado> anuncios = new ArrayList<>();
    private final RegistroEvento registro;

    public RegistroAtaque() {
        this(new RegistroEvento());
    }
    public RegistroAtaque(RegistroEvento registro) {
        this.registro = registro;
    }
    public void registrar(AtaqueAnunciado anuncio) {
        if (anuncio != null) {
            anuncios.add(anuncio);
            registro.registrar("Vek anuncia su ataque.");
        }
    }

    public List<AtaqueAnunciado> obtenerTodos() {
        return Collections.unmodifiableList(anuncios);
    }

    public void limpiar() {
        anuncios.clear();
    }

    public boolean estaVacio() {
        return anuncios.isEmpty();
    }

    public void resolverTodos(Tablero tablero) {
        List<AtaqueAnunciado> aResolver = new ArrayList<>(anuncios);
        anuncios.clear();

        for (AtaqueAnunciado anuncio : aResolver) {
            anuncio.resolver(tablero);
            registro.registrar("Vek ejecuta su ataque.");
        }
    }
}
