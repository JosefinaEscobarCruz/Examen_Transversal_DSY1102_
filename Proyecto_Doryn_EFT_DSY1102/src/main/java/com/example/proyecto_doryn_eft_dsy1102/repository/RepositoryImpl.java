package com.example.proyecto_doryn_eft_dsy1102.repository;

import com.example.proyecto_doryn_eft_dsy1102.dao.GimnasioDAO;
import com.example.proyecto_doryn_eft_dsy1102.dao.GimnasioMySQLDAO;
import com.example.proyecto_doryn_eft_dsy1102.dao.PersistenciaException;
import com.example.proyecto_doryn_eft_dsy1102.dao.PropietarioDAO;
import com.example.proyecto_doryn_eft_dsy1102.dao.PropietarioMySQLDAO;

import com.example.proyecto_doryn_eft_dsy1102.model.RegistroGimnasio;
import com.example.proyecto_doryn_eft_dsy1102.model.Propietario;

import java.util.List;
import java.util.Optional;

public class RepositoryImpl implements Repository {

    private final GimnasioDAO gimnasioDAO;
    private final PropietarioDAO propietarioDAO;

    public RepositoryImpl() {
        this.gimnasioDAO = new GimnasioMySQLDAO();
        this.propietarioDAO = new PropietarioMySQLDAO();
    }

    @Override
    public List<RegistroGimnasio> listarGimnasios() {
        try {
            return gimnasioDAO.listarTodos();
        } catch (PersistenciaException e) {
            throw new IllegalStateException(
                    "No fue posible listar los gimnasios.", e);
        }
    }

    @Override
    public Optional<RegistroGimnasio> buscarGimnasio(String codigo) {
        try {
            return gimnasioDAO.buscarPorCodigo(codigo);
        } catch (PersistenciaException e) {
            throw new IllegalStateException(
                    "No fue posible buscar el gimnasio.", e);
        }
    }

    @Override
    public void agregarGimnasio(RegistroGimnasio registro) {
        try {
            gimnasioDAO.insertar(registro);
        } catch (PersistenciaException e) {
            throw new IllegalStateException(
                    "No fue posible registrar el gimnasio.", e);
        }
    }

    @Override
    public void actualizarGimnasio(RegistroGimnasio registro) {
        try {
            gimnasioDAO.actualizar(registro);
        } catch (PersistenciaException e) {
            throw new IllegalStateException(
                    "No fue posible actualizar el gimnasio.", e);
        }
    }

    @Override
    public void eliminarGimnasio(String codigo) {
        try {
            gimnasioDAO.eliminar(codigo);
        } catch (PersistenciaException e) {
            throw new IllegalStateException(
                    "No fue posible eliminar el gimnasio.", e);
        }
    }

    @Override
    public int calcularMensualidad(RegistroGimnasio registro) {

        int mensualidadBase =
                registro.getGimnasio().calcularMensualidad();

        String rutPropietario =
                registro.getPropietario().getRut();

        int cantidadGimnasios = 0;

        for (RegistroGimnasio r : listarGimnasios()) {

            if (r.getPropietario().getRut().equals(rutPropietario)) {
                cantidadGimnasios++;
            }
        }

        if (cantidadGimnasios >= 3) {
            return (int) Math.round(mensualidadBase * 0.90);
        }

        return mensualidadBase;
    }

    @Override
    public List<Propietario> listarPropietarios() {
        try {
            return propietarioDAO.obtenerTodos();
        } catch (PersistenciaException e) {
            throw new IllegalStateException(
                    "No fue posible cargar los propietarios.", e);
        }
    }
}