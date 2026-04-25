package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.Usuario;
import java.util.List;

public interface UsuarioDAO {
    void guardar(Usuario usuario);
    void actualizar(Usuario usuario);
    void eliminar(Long id);
    Usuario obtenerPorId(Long id);
    Usuario obtenerPorEmail(String email);
    List<Usuario> listarTodos();
}
