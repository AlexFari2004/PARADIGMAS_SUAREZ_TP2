package edu.fiuba.algo3.vistas;

import javafx.scene.media.AudioClip;

public class SonidoJuego {
    private static final AudioClip OK = cargar("/audios/ok.wav");
    private static final AudioClip MECH = cargar("/audios/mech.wav");
    private static final AudioClip VEK = cargar("/audios/vek1.wav");


    private SonidoJuego() {};

    public static void ok() {
        reproducir(OK);
    }

    public static void mech() {
        reproducir(MECH);
    }

    public static void vek() {
        reproducir(VEK);
    }

    private static AudioClip cargar(String ruta) {
        try {
            return new AudioClip(App.class.getResource(ruta).toExternalForm());
        } catch (RuntimeException error) {
            return null;
        }
    }

    private static void reproducir(AudioClip clip) {
        if (clip != null) {
            clip.play(0.45);
        }
    }

}
