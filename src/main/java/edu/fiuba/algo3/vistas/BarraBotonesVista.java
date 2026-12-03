package edu.fiuba.algo3.vistas;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class BarraBotonesVista extends VBox {

    private final Button botonMover;
    private final Button botonAtacar;
    private final Button botonDeshacer;
    private final Button botonFinalizarTurno;

    public BarraBotonesVista(BotonVista botonVista) {

        super(15);

        this.botonMover = botonVista.crearBoton("Mover");
        this.botonAtacar = botonVista.crearBoton("Atacar");
        this.botonDeshacer = botonVista.crearBoton("Deshacer");
        this.botonFinalizarTurno = botonVista.crearBoton("Finalizar turno");

        setAlignment(Pos.CENTER);
        setPrefSize(598, 318);
        setStyle("-fx-background-color: #DADADA;");

        getChildren().addAll(
                botonMover,
                botonAtacar,
                botonDeshacer,
                botonFinalizarTurno
        );
    }

    public Button getBotonAtacar() {
        return botonAtacar;
    }

    public Button getBotonDeshacer() {
        return botonDeshacer;
    }

    public Button getBotonFinalizarTurno() {
        return botonFinalizarTurno;
    }

    public Button getBotonMover() {
        return botonMover;
    }
}
