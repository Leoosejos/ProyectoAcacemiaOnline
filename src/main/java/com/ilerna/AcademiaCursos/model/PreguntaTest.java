package com.ilerna.AcademiaCursos.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class PreguntaTest {

    private int numero;
    private String texto;
    private Map<String, String> opciones = new LinkedHashMap<>();
    private String tipo; // "TEST" | "DESARROLLO"
    private String respuestaCorrecta;

    public PreguntaTest(int numero, String texto, String tipo) {
        this.numero = numero;
        this.texto = texto;
        this.tipo = tipo;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public Map<String, String> getOpciones() { return opciones; }
    public void setOpciones(Map<String, String> opciones) { this.opciones = opciones; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getRespuestaCorrecta() { return respuestaCorrecta; }
    public void setRespuestaCorrecta(String r) { this.respuestaCorrecta = r; }
}
