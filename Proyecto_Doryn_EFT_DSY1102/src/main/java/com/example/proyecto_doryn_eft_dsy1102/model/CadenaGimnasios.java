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
        if (sucursales < 1 || sucursales > 10000) {
            throw new IllegalArgumentException("Sucursales fuera de rango");
        }
        this.sucursales = sucursales;
    }

    public int getCantidadPlanes() {
        return cantidadPlanes;
    }

    public void setCantidadPlanes(int cantidadPlanes) {
        if (cantidadPlanes < 1 || cantidadPlanes > 10000) {
            throw new IllegalArgumentException("Planes fuera de rango");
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
        return 90000 + (sucursales - 1) * 20000
                + (cantidadPlanes - 1) * 10000;
    }
}