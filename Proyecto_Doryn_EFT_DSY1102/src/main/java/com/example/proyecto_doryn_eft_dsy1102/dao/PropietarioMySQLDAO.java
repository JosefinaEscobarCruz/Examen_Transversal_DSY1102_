package com.example.proyecto_doryn_eft_dsy1102.dao;

import com.example.proyecto_doryn_eft_dsy1102.conexion.ConexionBD;
import com.example.proyecto_doryn_eft_dsy1102.model.Propietario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PropietarioMySQLDAO implements PropietarioDAO {
    @Override
    public List<Propietario> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT id_propietario, rut, nombre, correo, telefono "
                + "FROM propietario ORDER BY id_propietario";
        List<Propietario> propietarios = new ArrayList<>();

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultados = sentencia.executeQuery()) {
            while (resultados.next()) {
                propietarios.add(mapearPropietario(resultados));
            }
            return propietarios;
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible leer los propietarios de la base de datos.", e);
        }
    }

    @Override
    public Optional<Propietario> buscarPorId(int id) throws PersistenciaException {
        String sql = "SELECT id_propietario, rut, nombre, correo, telefono "
                + "FROM propietario WHERE id_propietario = ?";
        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet resultados = sentencia.executeQuery()) {
                if (resultados.next()) {
                    return Optional.of(mapearPropietario(resultados));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible buscar el propietario.", e);
        }
    }

    @Override
    public Optional<Propietario> buscarPorRut(String rut) throws PersistenciaException {
        String sql = "SELECT id_propietario, rut, nombre, correo, telefono "
                + "FROM propietario WHERE rut = ?";
        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, rut);
            try (ResultSet resultados = sentencia.executeQuery()) {
                if (resultados.next()) {
                    return Optional.of(mapearPropietario(resultados));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible buscar el propietario por RUT.", e);
        }
    }

    @Override
    public void insertar(Propietario propietario) throws PersistenciaException {
        String sql = "INSERT INTO propietario (rut, nombre, correo, telefono) VALUES (?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            asignarDatos(sentencia, propietario);
            if (sentencia.executeUpdate() != 1) {
                throw new SQLException("No se insertó el propietario.");
            }
            try (ResultSet claves = sentencia.getGeneratedKeys()) {
                if (!claves.next()) {
                    throw new SQLException("No se generó el identificador del propietario.");
                }
                propietario.setId(claves.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar el propietario.", e);
        }
    }

    @Override
    public void actualizar(Propietario propietario) throws PersistenciaException {
        String sql = "UPDATE propietario SET rut = ?, nombre = ?, correo = ?, telefono = ? "
                + "WHERE id_propietario = ?";
        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            asignarDatos(sentencia, propietario);
            sentencia.setInt(5, propietario.getId());
            if (sentencia.executeUpdate() != 1) {
                throw new SQLException("No existe un propietario con ese identificador.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible actualizar el propietario.", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM propietario WHERE id_propietario = ?";
        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            if (sentencia.executeUpdate() != 1) {
                throw new SQLException("No existe un propietario con ese identificador.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el propietario.", e);
        }
    }

    private void asignarDatos(PreparedStatement sentencia, Propietario propietario) throws SQLException {
        sentencia.setString(1, propietario.getRut());
        sentencia.setString(2, propietario.getNombre());
        sentencia.setString(3, propietario.getCorreo());
        sentencia.setString(4, propietario.getTelefono());
    }

    private Propietario mapearPropietario(ResultSet resultados) throws SQLException {
        return new Propietario(
                resultados.getInt("id_propietario"),
                resultados.getString("rut"),
                resultados.getString("nombre"),
                resultados.getString("correo"),
                resultados.getString("telefono"));
    }
}
