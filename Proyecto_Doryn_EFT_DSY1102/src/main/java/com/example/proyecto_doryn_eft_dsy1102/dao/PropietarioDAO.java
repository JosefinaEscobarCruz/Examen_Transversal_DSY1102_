package com.example.proyecto_doryn_eft_dsy1102.dao;

import com.example.proyecto_doryn_eft_dsy1102.model.Propietario;

import java.util.List;
import java.util.Optional;

public interface PropietarioDAO {
    List<Propietario> obtenerTodos() throws PersistenciaException;

    Optional<Propietario> buscarPorId(int id) throws PersistenciaException;

    Optional<Propietario> buscarPorRut(String rut) throws PersistenciaException;

    void insertar(Propietario propietario) throws PersistenciaException;

    void actualizar(Propietario propietario) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}
