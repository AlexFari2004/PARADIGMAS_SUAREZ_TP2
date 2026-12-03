package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Observador;
import edu.fiuba.algo3.modelo.tablero.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.TipoCasilla;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

import java.net.URL;
import java.util.Map;
import java.util.function.Consumer;

public class TableroVista extends GridPane implements Observador {

    private static final int FILAS = 8;
    private static final int COLUMNAS = 8;
    private static final int TAMAÑO_CASILLA = 96;
    private static final int DIMENSION_TABLERO = 768;

    private final Tablero tablero;
    private final Map<TipoCasilla, Image> imagenesTerrenos;
    private final Map<String, Image> imagenesUnidades;

    private Consumer<Posicion> clickEnCasilla;

    public TableroVista(Tablero tablero) {

        this.tablero = tablero;

        this.imagenesTerrenos = Map.of(
                TipoCasilla.SUELO, obtenerImagen("/Imagenes/Suelo.png"),
                TipoCasilla.EDIFICIO, obtenerImagen("/Imagenes/Edificio.png"),
                TipoCasilla.MONTANIA, obtenerImagen("/Imagenes/Montaña.png"),
                TipoCasilla.AGUA, obtenerImagen("/Imagenes/Agua.png"),
                TipoCasilla.ACIDO, obtenerImagen("/Imagenes/Acido.png")
        );

        this.imagenesUnidades = Map.of(
                "MechCombate", obtenerImagen("/Imagenes/Mech-combate.png"),
                "MechDeArtilleria", obtenerImagen("/Imagenes/Mech-artilleria.png"),
                "MechCanion", obtenerImagen("/Imagenes/Mech-cañon.png"),
                "VekAvispon", obtenerImagen("/Imagenes/Vek-avispon.png"),
                "VekLuciernaga", obtenerImagen("/Imagenes/Vek-luciernaga.png"),
                "VekSaltador", obtenerImagen("/Imagenes/Vek-saltador.png")
        );

        setPrefSize(DIMENSION_TABLERO, DIMENSION_TABLERO);

        tablero.agregarObservador(this);

        cargarTablero();
    }

    private Image obtenerImagen(String ruta) {

        URL imagen = getClass().getResource(ruta);

        return new Image(imagen.toExternalForm());
    }

    private void cargarTablero() {

        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {

                Posicion posicion = new Posicion(fila, columna);
                Casilla casilla = tablero.obtenerCasilla(posicion);

                StackPane casillaVista = crearCasilla(casilla, posicion);
                add(casillaVista, columna, fila);
            }
        }
    }

    private StackPane crearCasilla(Casilla casilla, Posicion posicion) {

        StackPane casillaVista = new StackPane();
        casillaVista.setPrefSize(TAMAÑO_CASILLA, TAMAÑO_CASILLA);

        Image imagenTerreno = imagenesTerrenos.get(casilla.getTipo());
        ImageView vistaTerreno = new ImageView(imagenTerreno);
        vistaTerreno.setFitWidth(TAMAÑO_CASILLA);
        vistaTerreno.setFitHeight(TAMAÑO_CASILLA);
        vistaTerreno.setPreserveRatio(false);

        casillaVista.getChildren().add(vistaTerreno);

        if (casilla.estaOcupada()) {
            UnidadVista unidadVista = new UnidadVista(
                    casilla.getUnidad(),
                    imagenesUnidades,
                    TAMAÑO_CASILLA
            );
            casillaVista.getChildren().add(unidadVista.crearVista());
        }

        casillaVista.setOnMouseClicked(event -> {
            if (clickEnCasilla != null) {
                clickEnCasilla.accept(posicion);
            }
        });

        return casillaVista;
    }

    @Override
    public void actualizar() {
        getChildren().clear();
        cargarTablero();
    }

    public void setClickEnCasilla(Consumer<Posicion> clickEnCasilla) {
        this.clickEnCasilla = clickEnCasilla;
    }
}