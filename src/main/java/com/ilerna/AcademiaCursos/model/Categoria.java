package com.ilerna.AcademiaCursos.model;

public class Categoria {

    private Long id;
    private String nombre;
    private String descripcion;
    private String slug; // Para SEO

    public Categoria() {}

    public Categoria(Long id, String nombre, String descripcion, String slug) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.slug = slug;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
}

