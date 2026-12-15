package com.example.proyecto_doryn_eft_dsy1102.controller;

import com.example.proyecto_doryn_eft_dsy1102.model.*;
import com.example.proyecto_doryn_eft_dsy1102.repository.Repository;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

public class GimnasioFormController {

    @FXML private Label lblTitulo;
    @FXML private Label lblError;

    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtDireccion;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtTelefono;

    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<Propietario> cmbPropietario;
    @FXML private ComboBox<String> cmbTipo;

    @FXML private VBox panelIndependiente;
    @FXML private VBox panelCadena;

    @FXML private TextField txtSuperficie;
    @FXML private TextField txtCapacidad;
    @FXML private TextField txtSucursales;
    @FXML private TextField txtPlanes;
    @FXML private CheckBox chkCentralizada;

    @FXML private Button btnGuardar;
    @FXML private Button btnCancelar;

    private Repository repository;
    private RegistroGimnasio registroOriginal;

    @FXML
    public void initialize() {

        cmbTipo.getItems().setAll(
                "Gimnasio independiente",
                "Cadena de gimnasios"
        );

        dpFecha.setValue(LocalDate.now());

        cmbTipo.valueProperty().addListener(
                (obs, anterior, nuevo) -> actualizarCampos()
        );

        btnCancelar.setOnAction(e -> cerrar());
        btnGuardar.setOnAction(e -> guardar());
        actualizarCampos();
    }

    private void actualizarCampos() {

        boolean independiente =
                "Gimnasio independiente".equals(cmbTipo.getValue());

        boolean cadena =
                "Cadena de gimnasios".equals(cmbTipo.getValue());

        panelIndependiente.setVisible(independiente);
        panelIndependiente.setManaged(independiente);
        panelIndependiente.setDisable(!independiente);

        panelCadena.setVisible(cadena);
        panelCadena.setManaged(cadena);
        panelCadena.setDisable(!cadena);
    }

    private void cerrar() {
        Stage ventana =
                (Stage) btnCancelar.getScene().getWindow();

        ventana.close();
    }
    public void configurarFormulario(
            Repository repository,
            java.util.List<Propietario> propietarios,
            RegistroGimnasio registro) {

        this.repository = repository;
        this.registroOriginal = registro;

        cmbPropietario.getItems().setAll(propietarios);

        if (registro != null) {

            lblTitulo.setText("Editar gimnasio");

            Gimnasio gimnasio = registro.getGimnasio();

            txtCodigo.setText(gimnasio.getCodigo());
            txtCodigo.setEditable(false);

            txtNombre.setText(gimnasio.getNombreComercial());
            txtDireccion.setText(gimnasio.getDireccion());
            txtCorreo.setText(gimnasio.getCorreoContacto());
            txtTelefono.setText(gimnasio.getTelefonoContacto());

            dpFecha.setValue(gimnasio.getFechaIncorporacion());

            cmbPropietario.setValue(registro.getPropietario());
            cmbTipo.setValue(gimnasio.getTipo());

            if (gimnasio instanceof GimnasioIndependiente) {
                GimnasioIndependiente independiente= (GimnasioIndependiente) gimnasio;

                txtSuperficie.setText(String.valueOf(
                        independiente.getSuperficieMetrosCuadrados()));

                txtCapacidad.setText(String.valueOf(
                        independiente.getCapacidadMaximaPersonas()));

            } else if (gimnasio instanceof CadenaGimnasios) {
                CadenaGimnasios cadena = (CadenaGimnasios) gimnasio;

                txtSucursales.setText(String.valueOf(
                        cadena.getSucursales()));

                txtPlanes.setText(String.valueOf(
                        cadena.getCantidadPlanes()));

                chkCentralizada.setSelected(
                        cadena.isAdministracionCentralizada());
            }

        } else {

            lblTitulo.setText("Registrar gimnasio");
            txtCodigo.setEditable(true);
        }

        actualizarCampos();
    }
    private void guardar() {

        lblError.setText("");

        try {

            if (repository == null) {
                throw new IllegalStateException(
                        "El formulario no ha sido configurado.");
            }

            if (txtCodigo.getText().isBlank()
                    || txtNombre.getText().isBlank()
                    || txtDireccion.getText().isBlank()
                    || txtCorreo.getText().isBlank()
                    || txtTelefono.getText().isBlank()
                    || dpFecha.getValue() == null
                    || cmbPropietario.getValue() == null
                    || cmbTipo.getValue() == null) {

                throw new IllegalArgumentException(
                        "Complete todos los campos obligatorios.");
            }

            String correo = txtCorreo.getText().trim();

            if (correo.isEmpty() || !correo.contains("@")
                    || !correo.contains(".")) {

                throw new IllegalArgumentException(
                        "Ingrese un correo electrónico válido.");
            }

            Gimnasio gimnasio;

            if ("Gimnasio independiente".equals(cmbTipo.getValue())) {

                int superficie = Integer.parseInt(
                        txtSuperficie.getText().trim());

                int capacidad = Integer.parseInt(
                        txtCapacidad.getText().trim());

                if (superficie <= 0 || capacidad <= 0)  {
                    throw new IllegalArgumentException(
                            "La superficie y capacidad deben ser positivas.");
                }

                gimnasio = new GimnasioIndependiente(
                        txtCodigo.getText().trim(),
                        txtNombre.getText().trim(),
                        txtDireccion.getText().trim(),
                        txtCorreo.getText().trim(),
                        txtTelefono.getText().trim(),
                        dpFecha.getValue(),
                        superficie,
                        capacidad
                );

            } else {

                int sucursales = Integer.parseInt(
                        txtSucursales.getText().trim());

                int planes = Integer.parseInt(
                        txtPlanes.getText().trim());

                if (sucursales <= 0 || planes <= 0) {
                    throw new IllegalArgumentException(
                            "Las sucursales y planes deben ser positivos.");
                }

                gimnasio = new CadenaGimnasios(
                        txtCodigo.getText().trim(),
                        txtNombre.getText().trim(),
                        txtDireccion.getText().trim(),
                        txtCorreo.getText().trim(),
                        txtTelefono.getText().trim(),
                        dpFecha.getValue(),
                        sucursales,
                        chkCentralizada.isSelected(),
                        planes
                );
            }
            if (registroOriginal != null) {
                switch (registroOriginal.getGimnasio().getEstado()) {

                    case "Activo":
                        gimnasio.activar();
                        break;

                    case "Suspendido":
                        gimnasio.activar();
                        gimnasio.suspender();
                        break;

                    case "Dado de baja":
                        gimnasio.darDeBaja();
                        break;

                    case "Pendiente de aprobación":
                        break;

                    default:
                        throw new IllegalStateException(
                                "Estado del gimnasio desconocido.");
                }
            }

            RegistroGimnasio registro = new RegistroGimnasio(
                    gimnasio,
                    cmbPropietario.getValue()
            );

            if (registroOriginal == null) {

                if (repository.buscarGimnasio(
                        txtCodigo.getText().trim()).isPresent()) {

                    throw new IllegalArgumentException(
                            "El código del gimnasio ya existe.");
                }

                repository.agregarGimnasio(registro);

            } else {
                repository.actualizarGimnasio(registro);
            }

            cerrar();

        } catch (NumberFormatException e) {

            lblError.setText(
                    "Ingrese valores numéricos válidos.");

        } catch (Exception e) {

            lblError.setText(e.getMessage());
        }
    }
}
