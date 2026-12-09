package com.example.proyecto_doryn_eft_dsy1102.model;
import java.util.Objects;
public record RegistroGimnasio(Gimnasio gimnasio, Propietario propietario) {
    public RegistroGimnasio { Objects.requireNonNull(gimnasio); Objects.requireNonNull(propietario); if(propietario.getId()<=0) throw new IllegalArgumentException("Propietario debe estar registrado"); }
}
