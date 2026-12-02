package edu.fiuba.algo3.audio;

import javafx.scene.media.AudioClip;

import java.net.URL;
import java.util.EnumMap;
import java.util.Map;

import edu.fiuba.algo3.audio.errors.SonidoNoEncontradoException;

public class ReproductorSonido {
    private static final Map<EfectoSonido, String> RUTAS = Map.of(
        EfectoSonido.MOVIMIENTO_MECH, "/Sonidos/movimiento-mech.wav",
        EfectoSonido.ATAQUE_PUNIO, "/Sonidos/ataque-punio.wav",
        EfectoSonido.ATAQUE_CANION, "/Sonidos/ataque-canion.wav"
    );

    private final Map<EfectoSonido, AudioClip> clips =
        new EnumMap<>(EfectoSonido.class);

    public ReproductorSonido() {
        for (EfectoSonido efecto : EfectoSonido.values()) {
            String ruta = obtenerRuta(efecto);
            URL recurso = ReproductorSonido.class.getResource(ruta);
            if (recurso == null) {
                throw new SonidoNoEncontradoException(
                    "No se encontró el recurso de sonido: " + ruta
                );
            }
            AudioClip clip = new AudioClip(recurso.toExternalForm());
            clips.put(efecto, clip);
        }
    }

    private String obtenerRuta(EfectoSonido efecto) {
        String ruta = RUTAS.get(efecto);
        if (ruta == null) {
            throw new SonidoNoEncontradoException(
                "No hay ruta para " + efecto
            );
        }
        return ruta;
    }

    public void reproducir(EfectoSonido efecto) {
        AudioClip clip = clips.get(efecto);
        if (clip == null) {
            throw new SonidoNoEncontradoException(
                "No hay clip cargado para " + efecto
            );
        }
        clip.play();
    }
}
