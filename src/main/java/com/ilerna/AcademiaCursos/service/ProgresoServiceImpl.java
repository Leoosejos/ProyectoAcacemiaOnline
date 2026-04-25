package com.ilerna.AcademiaCursos.service;

import com.ilerna.AcademiaCursos.repository.ProgresoDAOJdbc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgresoServiceImpl implements ProgresoService {

    @Autowired
    private ProgresoDAOJdbc progresoDAO;

    @Override
    public void marcarCompletada(Long alumnoId, Long leccionId) {
        if (alumnoId == null || leccionId == null) {
            System.err.println("❌ El ID del alumno o lección no puede ser nulo.");
            return;
        }
        progresoDAO.marcarCompletada(alumnoId, leccionId);
    }

    @Override
    public void desmarcarCompletada(Long alumnoId, Long leccionId) {
        if (alumnoId == null || leccionId == null) {
            System.err.println("❌ El ID del alumno o lección no puede ser nulo.");
            return;
        }
        progresoDAO.desmarcarCompletada(alumnoId, leccionId);
    }

    @Override
    public boolean estaCompletada(Long alumnoId, Long leccionId) {
        if (alumnoId == null || leccionId == null) {
            System.err.println("❌ El ID del alumno o lección no puede ser nulo.");
            return false;
        }
        return progresoDAO.estaCompletada(alumnoId, leccionId);
    }

    @Override
    public List<Long> obtenerLeccionesCompletadas(Long alumnoId, Long cursoId) {
        if (alumnoId == null || cursoId == null) {
            System.err.println("❌ El ID del alumno o curso no puede ser nulo.");
            return List.of();
        }
        return progresoDAO.getLeccionesCompletadas(alumnoId, cursoId);
    }

    @Override
    public double obtenerPorcentajeProgreso(Long alumnoId, Long cursoId) {
        if (alumnoId == null || cursoId == null) {
            System.err.println("❌ El ID del alumno o curso no puede ser nulo.");
            return 0.0;
        }
        return progresoDAO.obtenerPorcentajeProgreso(alumnoId, cursoId);
    }

    @Override
    public int contarLeccionesCompletadas(Long alumnoId, Long cursoId) {
        if (alumnoId == null || cursoId == null) {
            System.err.println("❌ El ID del alumno o curso no puede ser nulo.");
            return 0;
        }
        return progresoDAO.contarLeccionesCompletadas(alumnoId, cursoId);
    }
}