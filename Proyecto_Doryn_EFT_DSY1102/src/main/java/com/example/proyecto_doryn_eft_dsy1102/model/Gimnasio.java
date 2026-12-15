package com.example.proyecto_doryn_eft_dsy1102.model;

import java.time.LocalDate;

public abstract class Gimnasio implements GestionableEstado {

    private static final String ESTADO_PENDIENTE = "Pendiente de aprobación";
    private static final String ESTADO_ACTIVO = "Activo";
    private static final String ESTADO_SUSPENDIDO = "Suspendido";
    private static final String ESTADO_DADO_DE_BAJA = "Dado de baja";

    private final String codigo;
    private String nombreComercial;
    private String direccion;
    private String correoContacto;
    private String telefonoContacto;
    private LocalDate fechaIncorporacion;
    private String estado;

    protected Gimnasio(String codigo, String nombreComercial, String direccion,
                       String correoContacto, String telefonoContacto,
                       LocalDate fechaIncorporacion) {
        this.codigo = validarCodigo(codigo);
        setNombreComercial(nombreComercial);
        setDireccion(direccion);
        setCorreoContacto(correoContacto);
        setTelefonoContacto(telefonoContacto);
        setFechaIncorporacion(fechaIncorporacion);
        this.estado = ESTADO_PENDIENTE;
    }

    public abstract String getTipo();

    public abstract int calcularMensualidad();

    private String validarCodigo(String codigo) {
        if (codigo == null || codigo.trim().length() != 12
                || !codigo.trim().startsWith("DOR-GYM-")) {
            throw new IllegalArgumentException(
                    "El código debe tener el formato DOR-GYM-0000 (cuatro dígitos al final).");
        }
        for (int i = 8; i < 12; i++) {
            char digito = codigo.trim().charAt(i);
            if (digito < '0' || digito > '9') {
                throw new IllegalArgumentException(
                        "El código debe tener el formato DOR-GYM-0000 (cuatro dígitos al final).");
            }
        }
        return codigo.trim();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        if (nombreComercial == null || nombreComercial.isBlank()
                || nombreComercial.trim().length() < 3 || nombreComercial.trim().length() > 80) {
            throw new IllegalArgumentException("El nombre comercial debe tener entre 3 y 80 caracteres.");
        }
        this.nombreComercial = nombreComercial.trim();
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.isBlank()
                || direccion.trim().length() < 5 || direccion.trim().length() > 120) {
            throw new IllegalArgumentException("La dirección debe tener entre 5 y 120 caracteres.");
        }
        this.direccion = direccion.trim();
    }

    public String getCorreoContacto() {
        return correoContacto;
    }

    public void setCorreoContacto(String correoContacto) {
        if (correoContacto == null) {
            throw new IllegalArgumentException("El correo de contacto debe tener un formato válido.");
        }
        String correoValidado = correoContacto.trim();
        int posicionArroba = correoValidado.indexOf('@');
        int posicionPunto = correoValidado.lastIndexOf('.');
        if (correoValidado.length() > 150 || posicionArroba <= 0
                || correoValidado.indexOf('@', posicionArroba + 1) >= 0
                || posicionPunto < posicionArroba + 2
                || posicionPunto == correoValidado.length() - 1
                || correoValidado.contains(" ")) {
            throw new IllegalArgumentException("El correo de contacto debe tener un formato válido.");
        }
        this.correoContacto = correoValidado;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        if (telefonoContacto == null || telefonoContacto.trim().length() != 9) {
            throw new IllegalArgumentException("El teléfono de contacto debe contener 9 dígitos numéricos.");
        }
        for (int i = 0; i < telefonoContacto.trim().length(); i++) {
            char digito = telefonoContacto.trim().charAt(i);
            if (digito < '0' || digito > '9') {
                throw new IllegalArgumentException("El teléfono de contacto debe contener 9 dígitos numéricos.");
            }
        }
        this.telefonoContacto = telefonoContacto.trim();
    }

    public LocalDate getFechaIncorporacion() {
        return fechaIncorporacion;
    }

    public void setFechaIncorporacion(LocalDate fechaIncorporacion) {
        if (fechaIncorporacion == null) {
            throw new IllegalArgumentException("La fecha de incorporación es obligatoria.");
        }
        this.fechaIncorporacion = fechaIncorporacion;
    }

    @Override
    public String getEstado() {
        return estado;
    }

    @Override
    public void activar() {
        if (!estado.equals(ESTADO_PENDIENTE) && !estado.equals(ESTADO_SUSPENDIDO)) {
            throw new IllegalStateException("Solo se puede activar un gimnasio pendiente o suspendido.");
        }
        estado = ESTADO_ACTIVO;
    }

    @Override
    public void suspender() {
        if (!estado.equals(ESTADO_ACTIVO)) {
            throw new IllegalStateException("Solo se puede suspender un gimnasio activo.");
        }
        estado = ESTADO_SUSPENDIDO;
    }

    @Override
    public void darDeBaja() {
        if (estado.equals(ESTADO_DADO_DE_BAJA)) {
            throw new IllegalStateException("El gimnasio ya está dado de baja.");
        }
        estado = ESTADO_DADO_DE_BAJA;
    }
}
