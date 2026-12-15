package com.example.proyecto_doryn_eft_dsy1102.model;

import java.time.LocalDate;

public class CadenaGimnasios extends Gimnasio {

    public static final String TIPO = "Cadena de gimnasios";

    private int sucursales;
    private int cantidadPlanes;
    private boolean administracionCentralizada;

    public CadenaGimnasios(String codigo, String nombreComercial,
                           String direccion, String correoContacto,
                           String telefonoContacto, LocalDate fechaIncorporacion,
                           int sucursales, boolean administracionCentralizada,
                           int cantidadPlanes) {

        super(codigo, nombreComercial, direccion, correoContacto,
                telefonoContacto, fechaIncorporacion);

        setSucursales(sucursales);
        setAdministracionCentralizada(administracionCentralizada);
        setCantidadPlanes(cantidadPlanes);
    }

    public int getSucursales() {
        return sucursales;
    }

    public void setSucursales(int sucursales) {
        if (sucursales < 2 || sucursales > 50) {
            throw new IllegalArgumentException(
                    "Las sucursales deben estar entre 2 y 50.");
        }
        this.sucursales = sucursales;
    }

    public int getCantidadPlanes() {
        return cantidadPlanes;
    }

    public void setCantidadPlanes(int cantidadPlanes) {
        if (cantidadPlanes < 1 || cantidadPlanes > 20) {
            throw new IllegalArgumentException(
                    "Los planes deben estar entre 1 y 20.");
        }
        this.cantidadPlanes = cantidadPlanes;
    }

    public boolean isAdministracionCentralizada() {
        return administracionCentralizada;
    }

    public void setAdministracionCentralizada(boolean administracionCentralizada) {
        this.administracionCentralizada = administracionCentralizada;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public int calcularMensualidad() {

        int mensualidad = 90000;

        mensualidad = mensualidad + (sucursales - 2) * 20000;
        mensualidad = mensualidad + (cantidadPlanes - 1) * 10000;

        return mensualidad;
    }
}