package edu.fiuba.algo3.audio;

import javafx.scene.media.AudioClip;

import java.net.URL;
import java.util.EnumMap;
import java.util.Map;

import edu.fiuba.algo3.audio.errors.SonidoNoEncontradoException;

public class ReproductorSonido {
    private static final Map<EfectoSonido, String> RUTAS = Map.ofEntries(
        Map.entry(EfectoSonido.MOVIMIENTO_MECH, "/audios/movimiento-mech.wav"),
        Map.entry(EfectoSonido.ATAQUE_PUNIO, "/audios/ataque-punio.wav"),
        Map.entry(EfectoSonido.ATAQUE_CANION, "/audios/ataque-canion.wav"),
        Map.entry(EfectoSonido.ATAQUE_ARTILLERIA, "/audios/ataque-artilleria.wav"),
        Map.entry(EfectoSonido.AVISO_ATAQUE_VEK, "/audios/aviso-ataque-vek.wav"),
        Map.entry(EfectoSonido.IMPACTO_VEK, "/audios/impacto-vek.wav"),
        Map.entry(EfectoSonido.MOVIMIENTO_VEK, "/audios/movimiento-vek.wav"),
        Map.entry(EfectoSonido.EMPUJE, "/audios/empuje.wav"),
        Map.entry(EfectoSonido.EDIFICIO_DESTRUIDO, "/audios/edificio-destruido.wav"),
        Map.entry(EfectoSonido.UNIDAD_DERROTADA, "/audios/unidad-derrotada.wav"),
        Map.entry(EfectoSonido.VICTORIA, "/audios/victoria.wav"),
        Map.entry(EfectoSonido.DERROTA, "/audios/derrota.wav"),
        Map.entry(EfectoSonido.RED_DANADA, "/audios/red-danada.wav")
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
