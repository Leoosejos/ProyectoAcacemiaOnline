package com.ilerna.AcademiaCursos.service;

import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.Leccion;
import java.util.List;

public interface CursoService {
    void guardar(Curso curso);
    void actualizar(Curso curso);
    void eliminar(Long id);
    Curso obtenerPorId(Long id);
    List<Curso> listarTodos();
    List<Curso> obtenerPorCategoria(Long categoriaId);
    List<Curso> obtenerCursosMasPopulares(int limite);
    List<Curso> listarMasEconomicos(int limite);
    List<Curso> listarRecientes(int limite);
    List<Leccion> obtenerLecciones(Long cursoId);
    int contarInscritos(Long cursoId);
}
