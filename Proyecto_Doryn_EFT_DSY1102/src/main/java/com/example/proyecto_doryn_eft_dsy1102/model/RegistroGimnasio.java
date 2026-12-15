package com.example.proyecto_doryn_eft_dsy1102.model;

public class RegistroGimnasio {

    private Gimnasio gimnasio;
    private Propietario propietario;

    public RegistroGimnasio(Gimnasio gimnasio, Propietario propietario) {
        this.gimnasio = gimnasio;
        this.propietario = propietario;
    }

    public Gimnasio getGimnasio() {
        return gimnasio;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setGimnasio(Gimnasio gimnasio) {
        this.gimnasio = gimnasio;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }
}