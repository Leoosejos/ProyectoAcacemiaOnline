package com.ilerna.AcademiaCursos.model;

public class Alumno extends Usuario {

    public Alumno() {}

    public Alumno(Long id, String nombre, String email, String password) {
        super(id, nombre, email, password);
    }
}
