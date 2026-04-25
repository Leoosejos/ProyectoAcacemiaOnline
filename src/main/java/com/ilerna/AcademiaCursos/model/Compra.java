package com.ilerna.AcademiaCursos.model;

import java.util.Date;

public class Compra {
    private Long id;
    private String alumnoNombre;
    private String cursoTitulo;
    private Date fecha;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAlumnoNombre() { return alumnoNombre; }
    public void setAlumnoNombre(String alumnoNombre) { this.alumnoNombre = alumnoNombre; }

    public String getCursoTitulo() { return cursoTitulo; }
    public void setCursoTitulo(String cursoTitulo) { this.cursoTitulo = cursoTitulo; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
}

