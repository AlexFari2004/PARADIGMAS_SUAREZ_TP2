package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class JuegoVista extends BorderPane {

    private final TableroVista tableroVista;
    private final BotonVista botonesVista;
    private final BarraBotonesVista barraBotonesVista;
    private final InfoVista infoVista;

    public JuegoVista(Tablero tablero) {

        this.tableroVista = new TableroVista(tablero);
        this.botonesVista = new BotonVista();
        this.barraBotonesVista = new BarraBotonesVista(botonesVista);
        this.infoVista = new InfoVista();

        VBox panelDerecho = new VBox();

        panelDerecho.setPrefSize(598, 768);
        panelDerecho.setMinSize(598, 768);
        panelDerecho.setMaxSize(598, 768);

        infoVista.setPrefSize(598, 450);
        barraBotonesVista.setPrefSize(598, 318);

        panelDerecho.getChildren().addAll(infoVista, barraBotonesVista);

        HBox contenido = new HBox();

        contenido.getChildren().addAll(tableroVista, panelDerecho);

        setCenter(contenido);
    }
}
