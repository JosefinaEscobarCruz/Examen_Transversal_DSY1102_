package com.example.proyecto_doryn_eft_dsy1102.dao;
import com.example.proyecto_doryn_eft_dsy1102.model.RegistroGimnasio;
import java.util.List;
import java.util.Optional;
public interface GimnasioDAO {
    void insertar(RegistroGimnasio registro);
    void actualizar(RegistroGimnasio registro);
    void eliminar(String codigo);
    Optional<RegistroGimnasio> buscarPorCodigo(String codigo);
    List<RegistroGimnasio> listarTodos();
}
