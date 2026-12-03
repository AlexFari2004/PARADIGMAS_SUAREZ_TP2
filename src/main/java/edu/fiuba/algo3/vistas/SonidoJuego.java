package edu.fiuba.algo3.vistas;

import javafx.scene.media.AudioClip;

public class SonidoJuego {
    private static final AudioClip CLICK = cargar("/audios/ok.wav");
    private static final AudioClip MECH_MOV = cargar("/audios/mechMov.wav");
    private static final AudioClip MECH_ATAQUE = cargar("/audios/mechAtaque.wav");
    private static final AudioClip VEK_MOV = cargar("/audios/vekMov.wav");
    private static final AudioClip VEK_ATAQUE = cargar("/audios/vekAtaque.wav");


    public SonidoJuego() {};

    public static void click() {
        reproducir(CLICK);
    }

    public static void mechMover() {
        reproducir(MECH_MOV);
    }
    public static void mechAtacar() {
        reproducir(MECH_ATAQUE);
    }

    public static void vekMover() {
        reproducir(VEK_MOV);
    }
    public static void vekAtacar() {
        reproducir(VEK_ATAQUE);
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
            clip.play(0.65);
        }
    }

}
