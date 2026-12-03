package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Juego;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class JuegoVista extends BorderPane {

    private final TableroVista tableroVista;
    private final BotonVista botonesVista;
    private final BarraBotonesVista barraBotonesVista;
    private final InfoVista infoVista;

    public JuegoVista(Juego juego) {

        this.tableroVista = new TableroVista(juego.obtenerTablero());
        this.botonesVista = new BotonVista();
        this.barraBotonesVista = new BarraBotonesVista(botonesVista);
        this.infoVista = new InfoVista(juego);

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

    public Button getBotonMover() {
        return barraBotonesVista.getBotonMover();
    }

    public Button getBotonAtacar() {
        return barraBotonesVista.getBotonAtacar();
    }

    public Button getBotonDeshacer() {
        return barraBotonesVista.getBotonDeshacer();
    }

    public Button getBotonFinalizarTurno() {
        return barraBotonesVista.getBotonFinalizarTurno();
    }

    public void setOnCasillaClick(Consumer<Posicion> accion) {
        tableroVista.setClickEnCasilla(accion);
    }
    public InfoVista getInfoVista() {
        return  infoVista;
    }

}
