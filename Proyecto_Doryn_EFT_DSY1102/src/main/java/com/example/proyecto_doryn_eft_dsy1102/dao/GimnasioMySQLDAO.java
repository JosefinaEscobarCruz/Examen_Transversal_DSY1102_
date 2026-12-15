package com.example.proyecto_doryn_eft_dsy1102.dao;

import com.example.proyecto_doryn_eft_dsy1102.conexion.ConexionBD;
import com.example.proyecto_doryn_eft_dsy1102.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public class GimnasioMySQLDAO implements GimnasioDAO {

    @Override
    public void insertar(RegistroGimnasio registro) throws PersistenciaException{

        String sql = "INSERT INTO gimnasio "
                + "(codigo, id_propietario, nombre_comercial, "
                + "direccion, correo_contacto, telefono_contacto, "
                + "fecha_incorporacion, estado, tipo, superficie, "
                + "capacidad, sucursales, administracion_centralizada, "
                + "cantidad_planes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            Gimnasio gimnasio = registro.getGimnasio();

            sentencia.setString(1, gimnasio.getCodigo());
            sentencia.setInt(2, registro.getPropietario().getId());
            sentencia.setString(3, gimnasio.getNombreComercial());
            sentencia.setString(4, gimnasio.getDireccion());
            sentencia.setString(5, gimnasio.getCorreoContacto());
            sentencia.setString(6, gimnasio.getTelefonoContacto());
            sentencia.setDate(7, Date.valueOf(gimnasio.getFechaIncorporacion()));
            sentencia.setString(8, gimnasio.getEstado());
            sentencia.setString(9, gimnasio.getTipo());

            if (gimnasio instanceof GimnasioIndependiente) {

                GimnasioIndependiente independiente =
                        (GimnasioIndependiente) gimnasio;

                sentencia.setInt(10, independiente.getSuperficieMetrosCuadrados());
                sentencia.setInt(11, independiente.getCapacidadMaximaPersonas());
                sentencia.setNull(12, Types.INTEGER);
                sentencia.setNull(13, Types.BOOLEAN);
                sentencia.setNull(14, Types.INTEGER);

            } else if (gimnasio instanceof CadenaGimnasios) {
                CadenaGimnasios cadena = (CadenaGimnasios) gimnasio;

                sentencia.setNull(10, Types.INTEGER);
                sentencia.setNull(11, Types.INTEGER);
                sentencia.setInt(12, cadena.getSucursales());
                sentencia.setBoolean(13, cadena.isAdministracionCentralizada());
                sentencia.setInt(14, cadena.getCantidadPlanes());
            }

            if (sentencia.executeUpdate() != 1) {
                throw new SQLException(
                        "No se pudo insertar el gimnasio.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible insertar el gimnasio.", e);
           }
    }
    @Override
    public void actualizar(RegistroGimnasio registro) throws PersistenciaException {

        String sql = "UPDATE gimnasio SET "
                + "id_propietario = ?, nombre_comercial = ?, "
                + "direccion = ?, correo_contacto = ?, "
                + "telefono_contacto = ?, fecha_incorporacion = ?, "
                + "estado = ?, tipo = ?, superficie = ?, "
                + "capacidad = ?, sucursales = ?, "
                + "administracion_centralizada = ?, "
                + "cantidad_planes = ? WHERE codigo = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            Gimnasio gimnasio = registro.getGimnasio();

            sentencia.setInt(1, registro.getPropietario().getId());
            sentencia.setString(2, gimnasio.getNombreComercial());
            sentencia.setString(3, gimnasio.getDireccion());
            sentencia.setString(4, gimnasio.getCorreoContacto());
            sentencia.setString(5, gimnasio.getTelefonoContacto());
            sentencia.setDate(6, Date.valueOf(gimnasio.getFechaIncorporacion()));
            sentencia.setString(7, gimnasio.getEstado());
            sentencia.setString(8, gimnasio.getTipo());

            if (gimnasio instanceof GimnasioIndependiente) {
                GimnasioIndependiente independiente = (GimnasioIndependiente) gimnasio;

                sentencia.setInt(9, independiente.getSuperficieMetrosCuadrados());
                sentencia.setInt(10, independiente.getCapacidadMaximaPersonas());
                sentencia.setNull(11, Types.INTEGER);
                sentencia.setNull(12, Types.BOOLEAN);
                sentencia.setNull(13, Types.INTEGER);

            } else if (gimnasio instanceof CadenaGimnasios) {
                CadenaGimnasios cadena = (CadenaGimnasios) gimnasio;

                sentencia.setNull(9, Types.INTEGER);
                sentencia.setNull(10, Types.INTEGER);
                sentencia.setInt(11, cadena.getSucursales());
                sentencia.setBoolean(12, cadena.isAdministracionCentralizada());
                sentencia.setInt(13, cadena.getCantidadPlanes());
            }

            sentencia.setString(14, gimnasio.getCodigo());

            if (sentencia.executeUpdate() != 1) {
                throw new SQLException("No se pudo actualizar el gimnasio.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible actualizar el gimnasio.", e);
        }
    }
    @Override
    public void eliminar(String codigo) throws PersistenciaException{
        String sql = "DELETE FROM gimnasio WHERE codigo = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, codigo);

            if (sentencia.executeUpdate() != 1) {
                throw new SQLException(
                        "No se pudo eliminar el gimnasio.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible eliminar el gimnasio.", e);
        }
    }
    @Override
    public Optional<RegistroGimnasio> buscarPorCodigo(String codigo) throws PersistenciaException{
        String sql = "SELECT * FROM gimnasio WHERE codigo = ?";

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, codigo);

            try (ResultSet resultados = sentencia.executeQuery()) {
                if (resultados.next()) {
                    return Optional.of(mapearGimnasio(resultados));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible buscar el gimnasio.", e);
        }
    }
    @Override
    public List<RegistroGimnasio> listarTodos() throws PersistenciaException {
        String sql = "SELECT * FROM gimnasio ORDER BY codigo";
        List<RegistroGimnasio> gimnasios = new ArrayList<>();

        try (Connection conexion = ConexionBD.getConnection();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultados = sentencia.executeQuery()) {

            while (resultados.next()) {
                gimnasios.add(mapearGimnasio(resultados));
            }

            return gimnasios;

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible listar los gimnasios.", e);
        }
    }
    private RegistroGimnasio mapearGimnasio(ResultSet resultados)
            throws SQLException, PersistenciaException{

        String codigo = resultados.getString("codigo");
        String nombre = resultados.getString("nombre_comercial");
        String direccion = resultados.getString("direccion");
        String correo = resultados.getString("correo_contacto");
        String telefono = resultados.getString("telefono_contacto");
        LocalDate fecha = resultados.getDate("fecha_incorporacion").toLocalDate();
        String tipo = resultados.getString("tipo");
        String estado = resultados.getString("estado");

        Gimnasio gimnasio;

        if (tipo.equals(GimnasioIndependiente.TIPO)) {

            gimnasio = new GimnasioIndependiente(
                    codigo, nombre, direccion, correo, telefono, fecha,
                    resultados.getInt("superficie"),
                    resultados.getInt("capacidad"));

        } else if (tipo.equals(CadenaGimnasios.TIPO)) {

            gimnasio = new CadenaGimnasios(
                    codigo, nombre, direccion, correo, telefono, fecha,
                    resultados.getInt("sucursales"),
                    resultados.getBoolean("administracion_centralizada"),
                    resultados.getInt("cantidad_planes"));

        } else {
            throw new SQLException("Tipo de gimnasio desconocido.");
        }

        switch (estado) {
            case "Activo":
                gimnasio.activar();
                break;

            case "Suspendido":
                gimnasio.activar();
                gimnasio.suspender();
                break;

            case "Dado de baja":
                gimnasio.darDeBaja();
                break;

            case "Pendiente de aprobación":
                break;

            default:
                throw new SQLException("Estado de gimnasio desconocido.");
        }

        PropietarioMySQLDAO propietarioDAO = new PropietarioMySQLDAO();

        Propietario propietario = propietarioDAO
                .buscarPorId(resultados.getInt("id_propietario"))
                .orElseThrow(() -> new SQLException(
                        "No se encontró el propietario."));

        return new RegistroGimnasio(gimnasio, propietario);
    }
}