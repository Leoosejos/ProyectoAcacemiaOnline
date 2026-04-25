package com.ilerna.AcademiaCursos.service;

import com.ilerna.AcademiaCursos.model.PreguntaTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

@Service
public class ContenidoService {

    private static final String[] NOMBRES_CLASES = {
        "clase_01_clase_1_bases_y_contexto.txt",
        "clase_02_clase_2_practica_guiada.txt",
        "clase_03_clase_3_repaso_y_reto_final.txt"
    };

    public String leerClase(String rutaMateria, int numClase) {
        if (rutaMateria == null || numClase < 1 || numClase > 3) return null;
        return leerArchivo("static/materia/" + rutaMateria + "/" + NOMBRES_CLASES[numClase - 1]);
    }

    public String leerEvaluacion(String rutaMateria) {
        if (rutaMateria == null) return null;
        return leerArchivo("static/lecciones/" + rutaMateria + "/prueba_evaluacion.txt");
    }

    public List<PreguntaTest> parsearEvaluacion(String rutaMateria) {
        String contenido = leerEvaluacion(rutaMateria);
        if (contenido == null) return null;

        List<PreguntaTest> preguntas = new ArrayList<>();
        Map<Integer, String> claveRespuestas = new HashMap<>();

        Pattern pPregunta = Pattern.compile("^(\\d+)\\. (.+)");
        Pattern pOpcion   = Pattern.compile("^\\s{2,}([A-D])\\)\\s+(.+)");
        Pattern pPlantilla = Pattern.compile("^(\\d+)\\. ([A-D])\\s*$");

        String seccion = "";
        PreguntaTest actual = null;

        for (String linea : contenido.split("\\r?\\n")) {
            String trim = linea.trim();

            if (trim.contains("PARTE A")) { seccion = "A"; actual = null; continue; }
            if (trim.contains("PARTE B")) { seccion = "B"; actual = null; continue; }
            if (trim.contains("PLANTILLA DE RESPUESTAS")) { seccion = "P"; continue; }
            if (trim.contains("CRITERIOS DE CORRECCIÓN") || trim.startsWith("FIN DE LA PRUEBA")) break;

            if ("A".equals(seccion)) {
                Matcher mP = pPregunta.matcher(linea);
                Matcher mO = pOpcion.matcher(linea);
                if (mP.find()) {
                    actual = new PreguntaTest(Integer.parseInt(mP.group(1)), mP.group(2).trim(), "TEST");
                    preguntas.add(actual);
                } else if (mO.find() && actual != null) {
                    actual.getOpciones().put(mO.group(1), mO.group(2).trim());
                }
            } else if ("B".equals(seccion)) {
                Matcher mP = pPregunta.matcher(linea);
                if (mP.find()) {
                    actual = new PreguntaTest(Integer.parseInt(mP.group(1)), mP.group(2).trim(), "DESARROLLO");
                    preguntas.add(actual);
                    actual = null;
                }
            } else if ("P".equals(seccion)) {
                Matcher mR = pPlantilla.matcher(trim);
                if (mR.find()) {
                    claveRespuestas.put(Integer.parseInt(mR.group(1)), mR.group(2));
                }
            }
        }

        for (PreguntaTest p : preguntas) {
            if ("TEST".equals(p.getTipo())) {
                p.setRespuestaCorrecta(claveRespuestas.get(p.getNumero()));
            }
        }

        return preguntas.isEmpty() ? null : preguntas;
    }

    private String leerArchivo(String path) {
        try {
            ClassPathResource resource = new ClassPathResource(path);
            byte[] bytes = resource.getInputStream().readAllBytes();
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return null;
        }
    }
}
