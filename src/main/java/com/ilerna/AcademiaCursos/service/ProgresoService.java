package com.ilerna.AcademiaCursos.service;

import java.util.List;

public interface ProgresoService {
    void marcarCompletada(Long alumnoId, Long leccionId);
    void desmarcarCompletada(Long alumnoId, Long leccionId);
    boolean estaCompletada(Long alumnoId, Long leccionId);
    List<Long> obtenerLeccionesCompletadas(Long alumnoId, Long cursoId);
    double obtenerPorcentajeProgreso(Long alumnoId, Long cursoId);
    int contarLeccionesCompletadas(Long alumnoId, Long cursoId);
}
