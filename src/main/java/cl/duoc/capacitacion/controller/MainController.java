package cl.duoc.capacitacion.controller;


import cl.duoc.capacitacion.dao.CapacitacionJsonDao;
import cl.duoc.capacitacion.dao.PersistenciaException;
import cl.duoc.capacitacion.model.Curso;
import cl.duoc.capacitacion.model.CursoCertificado;
import cl.duoc.capacitacion.model.CursoLibre;
import cl.duoc.capacitacion.repository.CursoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {
    private static final String TIPO_CURSO_CERTIFICADO = "Curso Certificado";
    private static final String TIPO_CURSO_LIBRE = "Curso Libre";

    private final CursoRepository repository = new CursoRepository(new CapacitacionJsonDao());
    private final ObservableList<Curso> datosTabla = FXCollections.observableArrayList();

    @FXML
    private ComboBox<String> cbTipos;

    @FXML
    private CheckBox chkDiploma;

    @FXML
    private CheckBox chkEvaluacion;

    @FXML
    private TableColumn<Curso, String> colCodigo;

    @FXML
    private TableColumn<Curso, String> colCosto;

    @FXML
    private TableColumn<Curso, String> colCupo;

    @FXML
    private TableColumn<Curso, String> colDuracion;

    @FXML
    private TableColumn<Curso, String> colTipo;

    @FXML
    private Label lblMensaje;

    @FXML
    private TableView<Curso> tabla;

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

    private Curso ConstruirDesdeFormulario(){
        String tipo = cbTipos.getValue();
        if(tipo == null){
            throw new IllegalArgumentException("Debe seleccionar Un tipo");
        }
        String codigo = txtCodigo.getText();
        int cupo = Integer.parseInt(txtCupo.getText());
        int duracion = Integer.parseInt(txtDuracion.getText());
        if(TIPO_CURSO_CERTIFICADO.equals(tipo)){
            String entidad = txtEntidad.getText();
            CursoCertificado cursoCertificado = new CursoCertificado(codigo,cupo,duracion,entidad,chkEvaluacion.isSelected());
            if (chkDiploma.isSelected()){
                cursoCertificado.emitirDiploma();
            }
            return cursoCertificado;
        }
        int incritos = Integer.parseInt(txtInscritos.getText());
        CursoLibre cursoLibre = new CursoLibre(codigo,cupo,duracion,incritos);
        return cursoLibre;
    }

    private void actualizarCampos(){
        String tipo = cbTipos.getValue();
        boolean esCursoCertificado = TIPO_CURSO_CERTIFICADO.equals(tipo);
        boolean esCursoLibre = TIPO_CURSO_LIBRE.equals(tipo);
        txtEntidad.setDisable(!esCursoCertificado);
        if (!esCursoCertificado) {
            txtEntidad.clear();
        }
        chkEvaluacion.setDisable(!esCursoCertificado);
        if (!esCursoCertificado) {
            chkEvaluacion.setSelected(false);
        }
        chkDiploma.setDisable(!esCursoCertificado);
        if (!esCursoCertificado) {
            chkDiploma.setSelected(false);
        }
        txtInscritos.setDisable(!esCursoLibre);
        if (!esCursoLibre) {
            txtInscritos.clear();
        }

    }

    private void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    private void limpiarFormulario() {
        txtCodigo.clear();
        txtCupo.clear();
        txtDuracion.clear();
        cbTipos.setValue(null);
        actualizarCampos();
    }
    private void refrescarTabla() {
        datosTabla.setAll(repository.listar());
    }

    @FXML
    public void initialize(){
        cbTipos.setButtonCell(new ListCell<>(){
            @Override
            protected void updateItem(String item, boolean empty){
                super.updateItem(item, empty);
                setText(empty || item == null ? cbTipos.getValue() : item);
            }
        });

        cbTipos.valueProperty().addListener((obs,antiguo,nuevo) -> actualizarCampos());

        colTipo.setCellValueFactory(celda -> new SimpleStringProperty(celda.getValue().getTipo()));
        colCodigo.setCellValueFactory(celda -> new SimpleStringProperty(String.valueOf(celda.getValue().getCodigo())));
        colCosto.setCellValueFactory(celda -> new SimpleStringProperty(String.valueOf(celda.getValue().calcularCosto())));
        colDuracion.setCellValueFactory(celda -> new SimpleStringProperty(String.valueOf(celda.getValue().getDuracionHoras())));
        colCupo.setCellValueFactory(celda -> new SimpleStringProperty(String.valueOf(celda.getValue().getCupoMaximo())));

        actualizarCampos();
        try {
            repository.cargar();
        }catch (Exception e){
            mostrarMensaje(e.getMessage());
        }
        refrescarTabla();
    }

    @FXML
    void onAgregar(ActionEvent event) {
        try {
            Curso nuevo = ConstruirDesdeFormulario();
            repository.agregar(nuevo);
            mostrarMensaje(nuevo.getCodigo() + " ( " + nuevo.getTipo() + " ) " + " Registrado Correctamente");
            limpiarFormulario();
        }catch (IllegalArgumentException | PersistenciaException e){
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    void onEliminar(ActionEvent event) {

    }

}
