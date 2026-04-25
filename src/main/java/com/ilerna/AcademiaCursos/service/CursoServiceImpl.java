package com.ilerna.AcademiaCursos.service;

import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.Leccion;
import com.ilerna.AcademiaCursos.repository.CursoDAOJdbc;
import com.ilerna.AcademiaCursos.repository.LeccionDAOJdbc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoDAOJdbc cursoDAO;

    @Autowired
    private LeccionDAOJdbc leccionDAO;

    @Override
    public void guardar(Curso curso) {
        if (curso.getTitulo() == null || curso.getTitulo().isEmpty()) {
            System.err.println("❌ El título del curso no puede estar vacío.");
            return;
        }
        cursoDAO.guardar(curso);
    }

    @Override
    public void actualizar(Curso curso) {
        if (curso.getId() == null || curso.getTitulo() == null || curso.getTitulo().isEmpty()) {
            System.err.println("❌ Datos inválidos para actualizar el curso.");
            return;
        }
        cursoDAO.actualizar(curso);
    }

    @Override
    public void eliminar(Long id) {
        if (id == null) {
            System.err.println("❌ El ID del curso no puede ser nulo.");
            return;
        }
        cursoDAO.eliminar(id);
    }

    @Override
    public Curso obtenerPorId(Long id) {
        if (id == null) {
            System.err.println("❌ El ID del curso no puede ser nulo.");
            return null;
        }
        return cursoDAO.obtenerPorId(id);
    }

    @Override
    public List<Curso> listarTodos() {
        return cursoDAO.listarTodos();
    }

    @Override
    public List<Curso> obtenerPorCategoria(Long categoriaId) {
        if (categoriaId == null) {
            System.err.println("❌ El ID de la categoría no puede ser nulo.");
            return List.of();
        }
        return cursoDAO.obtenerPorCategoria(categoriaId);
    }

    @Override
    public List<Curso> obtenerCursosMasPopulares(int limite) {
        if (limite <= 0) {
            System.err.println("❌ El límite debe ser mayor que 0.");
            return List.of();
        }
        return cursoDAO.obtenerCursosMasPopulares(limite);
    }

    @Override
    public List<Curso> listarMasEconomicos(int limite) {
        if (limite <= 0) return List.of();
        return cursoDAO.listarMasEconomicos(limite);
    }

    @Override
    public List<Curso> listarRecientes(int limite) {
        if (limite <= 0) return List.of();
        return cursoDAO.listarRecientes(limite);
    }

    @Override
    public List<Leccion> obtenerLecciones(Long cursoId) {
        if (cursoId == null) {
            System.err.println("❌ El ID del curso no puede ser nulo.");
            return List.of();
        }
        return leccionDAO.obtenerPorCurso(cursoId);
    }

    @Override
    public int contarInscritos(Long cursoId) {
        if (cursoId == null) {
            System.err.println("❌ El ID del curso no puede ser nulo.");
            return 0;
        }
        return cursoDAO.contarInscritos(cursoId);
    }
}
