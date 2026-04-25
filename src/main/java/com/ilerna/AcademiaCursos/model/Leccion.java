package com.ilerna.AcademiaCursos.model;

public class Leccion {

    private Long id;
    private String titulo;
    private String urlVideo;
    private int orden;
    private Long cursoId;
    private String rutaMateria;

    public Leccion() {}

    public Leccion(Long id, String titulo, String urlVideo, int orden, Long cursoId) {
        this.id = id;
        this.titulo = titulo;
        this.urlVideo = urlVideo;
        this.orden = orden;
        this.cursoId = cursoId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getUrlVideo() { return urlVideo; }
    public void setUrlVideo(String urlVideo) { this.urlVideo = urlVideo; }

    public int getOrden() { return orden; }
    public void setOrden(int orden) { this.orden = orden; }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public String getRutaMateria() { return rutaMateria; }
    public void setRutaMateria(String rutaMateria) { this.rutaMateria = rutaMateria; }
}