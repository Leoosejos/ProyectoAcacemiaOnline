package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.Curso;
import java.util.List;

public interface CursoDAO {
    void guardar(Curso curso);
    void actualizar(Curso curso);
    void eliminar(Long id);
    Curso obtenerPorId(Long id);
    List<Curso> listarTodos();
}