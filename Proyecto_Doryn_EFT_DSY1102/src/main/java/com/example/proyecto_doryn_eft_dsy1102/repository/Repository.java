package com.example.proyecto_doryn_eft_dsy1102.repository;

import com.example.proyecto_doryn_eft_dsy1102.model.RegistroGimnasio;

import java.util.List;

public interface Repository {
    List<RegistroGimnasio> listarGimnasios();

    int calcularMensualidad(RegistroGimnasio registro);

    void eliminarGimnasio(String codigo);
}
