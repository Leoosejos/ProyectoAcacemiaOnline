package com.ilerna.AcademiaCursos.model;

import java.util.Date;

public class TarjetaCredito {
    private Long id;
    private Long alumnoId;
    private String numeroTarjeta;
    private String nombreTitular;
    private String fechaVencimiento;
    private String cvv;
    private Date createdAt;

    public TarjetaCredito() {}

    public TarjetaCredito(Long alumnoId, String numeroTarjeta, String nombreTitular, String fechaVencimiento, String cvv) {
        this.alumnoId = alumnoId;
        this.numeroTarjeta = numeroTarjeta;
        this.nombreTitular = nombreTitular;
        this.fechaVencimiento = fechaVencimiento;
        this.cvv = cvv;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getAlumnoId() { return alumnoId; }
    public void setAlumnoId(Long alumnoId) { this.alumnoId = alumnoId; }

    public String getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(String numeroTarjeta) { this.numeroTarjeta = numeroTarjeta; }

    public String getNombreTitular() { return nombreTitular; }
    public void setNombreTitular(String nombreTitular) { this.nombreTitular = nombreTitular; }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    // Método para mostrar tarjeta enmascarada (seguridad)
    public String getNumeroEnmascarado() {
        if (numeroTarjeta != null && numeroTarjeta.length() >= 4) {
            return "****" + numeroTarjeta.substring(numeroTarjeta.length() - 4);
        }
        return "****";
    }
}

