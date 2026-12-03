package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Unidad;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Map;

public class UnidadVista {

    private final Unidad unidad;
    private final Map<String, Image> imagenesUnidades;
    private final double tamanio;

    public UnidadVista(Unidad unidad, Map<String, Image> imagenesUnidades, double tamanio) {
        this.unidad = unidad;
        this.imagenesUnidades = imagenesUnidades;
        this.tamanio = tamanio;
    }

    public ImageView crearVista() {
        String nombreClase = unidad.getClass().getSimpleName();
        Image imagen = imagenesUnidades.get(nombreClase);

        ImageView vistaUnidad = new ImageView(imagen);
        vistaUnidad.setFitWidth(tamanio * 0.65);
        vistaUnidad.setFitHeight(tamanio * 0.65);
        vistaUnidad.setPreserveRatio(true);
        vistaUnidad.setMouseTransparent(true);

        return vistaUnidad;
    }
}
