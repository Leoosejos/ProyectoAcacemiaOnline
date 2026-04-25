package com.ilerna.AcademiaCursos.service;

import com.ilerna.AcademiaCursos.model.Alumno;
import com.ilerna.AcademiaCursos.repository.AlumnoDAOJdbc;
import com.ilerna.AcademiaCursos.repository.MatriculaDAOJdbc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlumnoServiceImpl {

    @Autowired
    private AlumnoDAOJdbc alumnoDAO;

    @Autowired
    private MatriculaDAOJdbc matriculaDAO;

    public Alumno obtenerPorEmail(String email) {
        if (email == null || email.isEmpty()) {
            System.err.println("❌ El email del alumno no puede estar vacío.");
            return null;
        }
        return (Alumno) alumnoDAO.obtenerPorEmail(email);
    }

    public Alumno obtenerPorId(Long id) {
        if (id == null) {
            System.err.println("❌ El ID del alumno no puede ser nulo.");
            return null;
        }
        return (Alumno) alumnoDAO.obtenerPorId(id);
    }

    public void guardar(Alumno alumno) {
        if (alumno.getNombre() == null || alumno.getNombre().isEmpty() || 
            alumno.getEmail() == null || alumno.getEmail().isEmpty()) {
            System.err.println("❌ El alumno debe tener nombre y email.");
            return;
        }
        alumnoDAO.guardar(alumno);
    }

    public void matricularEnCurso(Long alumnoId, Long cursoId) {
        if (alumnoId == null || cursoId == null) {
            System.err.println("❌ El ID del alumno y del curso no pueden ser nulos.");
            return;
        }
        matriculaDAO.matricular(alumnoId, cursoId);
    }

    public void desmatricular(Long alumnoId, Long cursoId) {
        if (alumnoId == null || cursoId == null) {
            System.err.println("❌ El ID del alumno y del curso no pueden ser nulos.");
            return;
        }
        matriculaDAO.desmatricular(alumnoId, cursoId);
    }
}
