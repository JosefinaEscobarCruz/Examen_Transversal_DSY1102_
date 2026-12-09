package com.example.proyecto_doryn_eft_dsy1102.model;

import java.time.LocalDate;

public class GimnasioIndependiente extends Gimnasio {
    public static final String TIPO = "Gimnasio independiente";
    private static final int TARIFA_BASE = 25_000;

    private int superficieMetrosCuadrados;
    private int capacidadMaximaPersonas;

    public GimnasioIndependiente(String codigo, String nombreComercial, String direccion,
                                 String correoContacto, String telefonoContacto,
                                 LocalDate fechaIncorporacion, int superficieMetrosCuadrados,
                                 int capacidadMaximaPersonas) {
        super(codigo, nombreComercial, direccion, correoContacto, telefonoContacto, fechaIncorporacion);
        setSuperficieMetrosCuadrados(superficieMetrosCuadrados);
        setCapacidadMaximaPersonas(capacidadMaximaPersonas);
    }

    @Override
    public int calcularMensualidad() {
        int recargo;
        if (capacidadMaximaPersonas <= 100) {
            recargo = 0;
        } else if (capacidadMaximaPersonas <= 200) {
            recargo = 10_000;
        } else if (capacidadMaximaPersonas <= 300) {
            recargo = 20_000;
        } else {
            recargo = 30_000;
        }
        return TARIFA_BASE + recargo;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    public int getSuperficieMetrosCuadrados() {
        return superficieMetrosCuadrados;
    }

    public void setSuperficieMetrosCuadrados(int superficieMetrosCuadrados) {
        if (superficieMetrosCuadrados < 40 || superficieMetrosCuadrados > 2500) {
            throw new IllegalArgumentException("La superficie debe estar entre 40 y 2.500 m².");
        }
        this.superficieMetrosCuadrados = superficieMetrosCuadrados;
    }

    public int getCapacidadMaximaPersonas() {
        return capacidadMaximaPersonas;
    }

    public void setCapacidadMaximaPersonas(int capacidadMaximaPersonas) {
        if (capacidadMaximaPersonas < 15 || capacidadMaximaPersonas > 500) {
            throw new IllegalArgumentException("La capacidad máxima debe estar entre 15 y 500 personas.");
        }
        this.capacidadMaximaPersonas = capacidadMaximaPersonas;
    }
}
