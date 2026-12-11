package com.example.proyecto_doryn_eft_dsy1102.dao;

import com.example.proyecto_doryn_eft_dsy1102.model.RegistroGimnasio;
import java.util.List;
import java.util.Optional;

public interface GimnasioDAO {

    void insertar(RegistroGimnasio registro)
            throws PersistenciaException;

    void actualizar(RegistroGimnasio registro)
            throws PersistenciaException;

    void eliminar(String codigo)
            throws PersistenciaException;

    Optional<RegistroGimnasio> buscarPorCodigo(String codigo)
            throws PersistenciaException;

    List<RegistroGimnasio> listarTodos()
            throws PersistenciaException;
}