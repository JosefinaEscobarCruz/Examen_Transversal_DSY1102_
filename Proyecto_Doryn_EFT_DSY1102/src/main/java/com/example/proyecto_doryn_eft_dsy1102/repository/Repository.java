package com.example.proyecto_doryn_eft_dsy1102.repository;

import com.example.proyecto_doryn_eft_dsy1102.model.RegistroGimnasio;
import com.example.proyecto_doryn_eft_dsy1102.model.Propietario;

import java.util.List;

import java.util.Optional;

public interface Repository {
    List<RegistroGimnasio> listarGimnasios();

    int calcularMensualidad(RegistroGimnasio registro);

    void eliminarGimnasio(String codigo);

    void agregarGimnasio(RegistroGimnasio registro);

    void actualizarGimnasio(RegistroGimnasio registro);

    Optional<RegistroGimnasio> buscarGimnasio(String codigo);

    List<Propietario> listarPropietarios();
}
