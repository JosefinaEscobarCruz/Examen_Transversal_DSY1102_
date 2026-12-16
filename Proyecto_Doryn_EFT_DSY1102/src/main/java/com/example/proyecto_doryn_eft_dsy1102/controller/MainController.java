package com.example.proyecto_doryn_eft_dsy1102.controller;

import com.example.proyecto_doryn_eft_dsy1102.model.CadenaGimnasios;
import com.example.proyecto_doryn_eft_dsy1102.model.GimnasioIndependiente;
import com.example.proyecto_doryn_eft_dsy1102.model.RegistroGimnasio;
import com.example.proyecto_doryn_eft_dsy1102.repository.Repository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Modality;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class MainController {
    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TableView<RegistroGimnasio> tablaGimnasios;
    @FXML private TableColumn<RegistroGimnasio, String> colCodigo;
    @FXML private TableColumn<RegistroGimnasio, String> colNombre;
    @FXML private TableColumn<RegistroGimnasio, String> colTipo;
    @FXML private TableColumn<RegistroGimnasio, String> colPropietario;
    @FXML private TableColumn<RegistroGimnasio, String> colEstado;
    @FXML private TableColumn<RegistroGimnasio, String> colMensualidad;
    @FXML private Button btnEliminar;
    @FXML private Button btnActivar;
    @FXML private Button btnSuspender;
    @FXML private Button btnDarDeBaja;
    @FXML private Label lblMensaje;

    private final ObservableList<RegistroGimnasio> gimnasios = FXCollections.observableArrayList();
    private FilteredList<RegistroGimnasio> gimnasiosFiltrados;
    private Repository repository;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(
                "Todos", "Gimnasio Independiente", "Cadena de Gimnasios"));
        cbTipo.setValue("Todos");

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getGimnasio().getCodigo()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getGimnasio().getNombreComercial()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getGimnasio().getTipo()));
        colPropietario.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPropietario().getNombre()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getGimnasio().getEstado()));
        colMensualidad.setCellValueFactory(c -> new SimpleStringProperty(
                formatearMensualidad(calcularMensualidad(c.getValue()))));

        gimnasiosFiltrados = new FilteredList<>(gimnasios, registro -> true);
        SortedList<RegistroGimnasio> gimnasiosOrdenados = new SortedList<>(gimnasiosFiltrados);
        gimnasiosOrdenados.comparatorProperty().bind(tablaGimnasios.comparatorProperty());
        tablaGimnasios.setItems(gimnasiosOrdenados);
        tablaGimnasios.setPlaceholder(new Label("No hay gimnasios para mostrar."));
        btnEliminar.disableProperty().bind(tablaGimnasios.getSelectionModel().selectedItemProperty().isNull());
        tablaGimnasios.getSelectionModel().selectedItemProperty().addListener(
                (observable, anterior, actual) -> actualizarBotonesEstado());
        actualizarBotonesEstado();

        txtBuscar.textProperty().addListener((observable, anterior, actual) -> aplicarFiltros());
        cbTipo.valueProperty().addListener((observable, anterior, actual) -> aplicarFiltros());
        cargarTabla();
    }

    public void setRepository(Repository repository) {
        this.repository = repository;
        cargarTabla();
    }

    public void cargarTabla() {
        if (repository == null) {
            gimnasios.clear();
            mostrarMensaje("Repository pendiente de conectar.");
            return;
        }
        try {
            List<RegistroGimnasio> lista = repository.listarGimnasios();
            tablaGimnasios.getSelectionModel().clearSelection();
            gimnasios.setAll(lista);
            aplicarFiltros();
            actualizarBotonesEstado();
            mostrarMensaje(lista.size() + " gimnasios cargados.");
        } catch (RuntimeException e) {
            mostrarMensaje("No fue posible cargar los gimnasios: " + e.getMessage());
        }
    }

    private void aplicarFiltros() {
        String tipo = cbTipo.getValue();
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();

        gimnasiosFiltrados.setPredicate(registro -> {
            String codigo = registro.getGimnasio().getCodigo().toLowerCase();
            String nombrePropietario = registro.getPropietario().getNombre().toLowerCase();
            boolean coincideBusqueda = texto.isEmpty()
                    || codigo.contains(texto)
                    || nombrePropietario.contains(texto);
            boolean coincideTipo = tipo == null || "Todos".equals(tipo)
                    || ("Gimnasio Independiente".equals(tipo)
                    && registro.getGimnasio() instanceof GimnasioIndependiente)
                    || ("Cadena de Gimnasios".equals(tipo)
                    && registro.getGimnasio() instanceof CadenaGimnasios);
            return coincideBusqueda && coincideTipo;
        });
    }

    @FXML
    private void onEliminar() {
        RegistroGimnasio seleccionado = tablaGimnasios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un gimnasio para eliminar.");
            return;
        }
        if (repository == null) {
            mostrarMensaje("Repository pendiente de conectar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("Eliminar " + seleccionado.getGimnasio().getNombreComercial());
        confirmacion.setContentText("¿Deseas eliminar el gimnasio "
                + seleccionado.getGimnasio().getCodigo() + "?");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                repository.eliminarGimnasio(seleccionado.getGimnasio().getCodigo());
                cargarTabla();
                mostrarMensaje("Gimnasio eliminado correctamente.");
            } catch (RuntimeException e) {
                mostrarMensaje("No fue posible eliminar el gimnasio: " + e.getMessage());
            }
        }
    }

    @FXML
    private void onActivar() {
        cambiarEstado("activar");
    }

    @FXML
    private void onSuspender() {
        cambiarEstado("suspender");
    }

    @FXML
    private void onDarDeBaja() {
        RegistroGimnasio seleccionado = tablaGimnasios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un gimnasio para dar de baja.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar baja");
        confirmacion.setHeaderText("Dar de baja " + seleccionado.getGimnasio().getNombreComercial());
        confirmacion.setContentText("¿Deseas dar de baja el gimnasio "
                + seleccionado.getGimnasio().getCodigo() + "?");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            cambiarEstado("dar de baja");
        }
    }

    private void cambiarEstado(String accion) {
        RegistroGimnasio seleccionado = tablaGimnasios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un gimnasio para cambiar su estado.");
            return;
        }
        if (repository == null) {
            mostrarMensaje("Repository pendiente de conectar.");
            return;
        }

        try {
            if ("activar".equals(accion)) {
                seleccionado.getGimnasio().activar();
            } else if ("suspender".equals(accion)) {
                seleccionado.getGimnasio().suspender();
            } else if ("dar de baja".equals(accion)) {
                seleccionado.getGimnasio().darDeBaja();
            }

            repository.actualizarGimnasio(seleccionado);
            cargarTabla();
            mostrarMensaje("Estado actualizado correctamente.");
        } catch (RuntimeException e) {
            cargarTabla();
            mostrarMensaje("No fue posible cambiar el estado: " + e.getMessage());
        }
    }

    private void actualizarBotonesEstado() {
        RegistroGimnasio seleccionado = tablaGimnasios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            btnActivar.setDisable(true);
            btnSuspender.setDisable(true);
            btnDarDeBaja.setDisable(true);
            return;
        }

        String estado = seleccionado.getGimnasio().getEstado();
        btnActivar.setDisable(!"Pendiente de aprobación".equals(estado)
                && !"Suspendido".equals(estado));
        btnSuspender.setDisable(!"Activo".equals(estado));
        btnDarDeBaja.setDisable("Dado de baja".equals(estado));
    }

    private int calcularMensualidad(RegistroGimnasio registro) {
        if (repository == null) {
            return registro.getGimnasio().calcularMensualidad();
        }
        return repository.calcularMensualidad(registro);
    }

    private String formatearMensualidad(int mensualidad) {
        return String.format(LOCALE_CL, "$%,d", mensualidad);
    }

    private void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }

    @FXML
    private void onAgregar() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditar() {

        RegistroGimnasio seleccionado =
                tablaGimnasios.getSelectionModel()
                        .getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje(
                    "Seleccione un gimnasio para editar.");
            return;
        }

        abrirFormulario(seleccionado);
    }

    private void abrirFormulario(RegistroGimnasio registro) {

        if (repository == null) {
            mostrarMensaje("Repository pendiente de conectar.");
            return;
        }

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/proyecto_doryn_eft_dsy1102/gimnasio-form.fxml"
                    )
            );

            Parent vista = loader.load();

            GimnasioFormController controlador =
                    loader.getController();

            controlador.configurarFormulario(
                    repository,
                    repository.listarPropietarios(),
                    registro
            );

            Stage ventana = new Stage();

            ventana.setTitle(registro == null
                    ? "Registrar gimnasio"
                    : "Editar gimnasio");

            ventana.initModality(Modality.WINDOW_MODAL);

            ventana.initOwner(
                    tablaGimnasios.getScene().getWindow());

            ventana.setScene(new Scene(vista));

            ventana.showAndWait();

            cargarTabla();
            tablaGimnasios.refresh();

        } catch (Exception e) {

            mostrarMensaje(
                    "No fue posible abrir el formulario: "
                            + e.getMessage());
        }
    }
}
