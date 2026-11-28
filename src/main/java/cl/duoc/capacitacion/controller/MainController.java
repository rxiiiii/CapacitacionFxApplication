package cl.duoc.capacitacion.controller;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {

    @FXML
    private ComboBox<?> cbTipos;

    @FXML
    private CheckBox chkDiploma;

    @FXML
    private CheckBox chkEvaluacion;

    @FXML
    private TableColumn<?, ?> colCodigo;

    @FXML
    private TableColumn<?, ?> colCosto;

    @FXML
    private TableColumn<?, ?> colCupo;

    @FXML
    private TableColumn<?, ?> colDuracion;

    @FXML
    private TableColumn<?, ?> colTipo;

    @FXML
    private Label lblMensaje;

    @FXML
    private TableView<?> tabla;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtCupo;

    @FXML
    private TextField txtDuracion;

    @FXML
    private TextField txtEntidad;

    @FXML
    private TextField txtInscritos;

    @FXML
    void onAgregar(ActionEvent event) {

    }

    @FXML
    void onEliminar(ActionEvent event) {

    }

}
