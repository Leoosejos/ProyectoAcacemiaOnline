package com.ilerna.AcademiaCursos.controller;

import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.Leccion;
import com.ilerna.AcademiaCursos.model.PreguntaTest;
import com.ilerna.AcademiaCursos.model.TarjetaCredito;
import com.ilerna.AcademiaCursos.repository.LeccionDAOJdbc;
import com.ilerna.AcademiaCursos.repository.MatriculaDAOJdbc;
import com.ilerna.AcademiaCursos.repository.TarjetaCreditoDAOJdbc;
import com.ilerna.AcademiaCursos.service.ContenidoService;
import com.ilerna.AcademiaCursos.service.CursoService;
import com.ilerna.AcademiaCursos.service.ProgresoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/alumno")
public class AlumnoController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private ProgresoService progresoService;

    @Autowired
    private ContenidoService contenidoService;

    @Autowired
    private MatriculaDAOJdbc matriculaDAO;

    @Autowired
    private LeccionDAOJdbc leccionDAO;

    @Autowired
    private TarjetaCreditoDAOJdbc tarjetaDAO;

    // Mis cursos
    @GetMapping("/mis-cursos")
    public String misCursos(@SessionAttribute(name = "alumnoId", required = false) Long alumnoId, Model model) {
        if (alumnoId == null) {
            return "redirect:/login";
        }

        List<Curso> cursos = matriculaDAO.getCursosByAlumno(alumnoId);
        model.addAttribute("cursos", cursos);
        return "alumno/miscursos";
    }

    // Ver lecciones de un curso
    @GetMapping("/curso/{cursoId}/lecciones")
    public String verLecciones(@PathVariable Long cursoId,
                               @RequestParam(required = false) Long leccionId,
                               @SessionAttribute(name = "alumnoId", required = false) Long alumnoId,
                               Model model) {
        if (alumnoId == null) {
            return "redirect:/login";
        }

        Curso curso = cursoService.obtenerPorId(cursoId);
        if (curso == null) {
            return "redirect:/alumno/mis-cursos";
        }

        if (!matriculaDAO.estaMatriculado(alumnoId, cursoId)) {
            return "redirect:/alumno/mis-cursos";
        }

        List<Leccion> lecciones = cursoService.obtenerLecciones(cursoId);
        List<Long> completadas = progresoService.obtenerLeccionesCompletadas(alumnoId, cursoId);
        double porcentaje = progresoService.obtenerPorcentajeProgreso(alumnoId, cursoId);

        Leccion leccionActual = null;
        Leccion leccionAnterior = null;
        Leccion leccionSiguiente = null;

        if (!lecciones.isEmpty()) {
            if (leccionId != null) {
                for (int i = 0; i < lecciones.size(); i++) {
                    if (lecciones.get(i).getId().equals(leccionId)) {
                        leccionActual = lecciones.get(i);
                        if (i > 0) leccionAnterior = lecciones.get(i - 1);
                        if (i < lecciones.size() - 1) leccionSiguiente = lecciones.get(i + 1);
                        break;
                    }
                }
            }
            if (leccionActual == null) {
                leccionActual = lecciones.get(0);
                if (lecciones.size() > 1) leccionSiguiente = lecciones.get(1);
            }
        }

        if (leccionActual != null && leccionActual.getRutaMateria() != null) {
            model.addAttribute("clase1", contenidoService.leerClase(leccionActual.getRutaMateria(), 1));
            model.addAttribute("clase2", contenidoService.leerClase(leccionActual.getRutaMateria(), 2));
            model.addAttribute("clase3", contenidoService.leerClase(leccionActual.getRutaMateria(), 3));
            model.addAttribute("preguntas", contenidoService.parsearEvaluacion(leccionActual.getRutaMateria()));
        }

        model.addAttribute("curso", curso);
        model.addAttribute("lecciones", lecciones);
        model.addAttribute("completadas", completadas);
        model.addAttribute("porcentaje", porcentaje);
        model.addAttribute("leccionActual", leccionActual);
        model.addAttribute("leccionAnterior", leccionAnterior);
        model.addAttribute("leccionSiguiente", leccionSiguiente);
        return "alumno/lecciones";
    }

    // Marcar lección como completada
    @PostMapping("/leccion/{leccionId}/completar")
    public String completarLeccion(@PathVariable Long leccionId,
                                   @RequestParam Long cursoId,
                                   @SessionAttribute(name = "alumnoId", required = false) Long alumnoId) {
        if (alumnoId == null) {
            return "redirect:/login";
        }

        progresoService.marcarCompletada(alumnoId, leccionId);
        return "redirect:/alumno/curso/" + cursoId + "/lecciones?leccionId=" + leccionId;
    }

    // Desmarcar lección como completada
    @PostMapping("/leccion/{leccionId}/descompletar")
    public String descompletarLeccion(@PathVariable Long leccionId,
                                      @RequestParam Long cursoId,
                                      @SessionAttribute(name = "alumnoId", required = false) Long alumnoId) {
        if (alumnoId == null) {
            return "redirect:/login";
        }

        progresoService.desmarcarCompletada(alumnoId, leccionId);
        return "redirect:/alumno/curso/" + cursoId + "/lecciones?leccionId=" + leccionId;
    }

    // Procesar quiz de evaluación
    @PostMapping("/leccion/{leccionId}/quiz")
    public String procesarQuiz(@PathVariable Long leccionId,
                               @RequestParam Long cursoId,
                               @RequestParam Map<String, String> params,
                               @SessionAttribute(name = "alumnoId", required = false) Long alumnoId,
                               RedirectAttributes redirectAttrs) {
        if (alumnoId == null) return "redirect:/login";

        Leccion leccion = leccionDAO.obtenerPorId(leccionId);
        if (leccion == null || leccion.getRutaMateria() == null) {
            return "redirect:/alumno/curso/" + cursoId + "/lecciones?leccionId=" + leccionId;
        }

        List<PreguntaTest> preguntas = contenidoService.parsearEvaluacion(leccion.getRutaMateria());
        if (preguntas == null) {
            return "redirect:/alumno/curso/" + cursoId + "/lecciones?leccionId=" + leccionId;
        }

        int correctas = 0;
        int totalTest = 0;
        for (PreguntaTest p : preguntas) {
            if ("TEST".equals(p.getTipo())) {
                totalTest++;
                String enviada = params.get("q" + p.getNumero());
                if (p.getRespuestaCorrecta() != null && p.getRespuestaCorrecta().equals(enviada)) {
                    correctas++;
                }
            }
        }

        double nota = totalTest > 0
            ? Math.round((correctas * 10.0 / totalTest) * 10.0) / 10.0
            : 0.0;

        redirectAttrs.addFlashAttribute("quizNota", nota);
        redirectAttrs.addFlashAttribute("quizCorrectas", correctas);
        redirectAttrs.addFlashAttribute("quizTotal", totalTest);

        return "redirect:/alumno/curso/" + cursoId + "/lecciones?leccionId=" + leccionId;
    }

    // Pantalla de confirmación de compra
    @GetMapping("/comprar/{cursoId}")
    public String mostrarCompra(@PathVariable Long cursoId,
                                @SessionAttribute(name = "alumnoId", required = false) Long alumnoId,
                                Model model) {
        if (alumnoId == null) {
            return "redirect:/login";
        }

        Curso curso = cursoService.obtenerPorId(cursoId);
        if (curso == null) {
            return "redirect:/cursos";
        }

        if (matriculaDAO.estaMatriculado(alumnoId, cursoId)) {
            return "redirect:/alumno/curso/" + cursoId + "/lecciones";
        }

        List<TarjetaCredito> tarjetas = tarjetaDAO.obtenerPorAlumno(alumnoId);
        model.addAttribute("curso", curso);
        model.addAttribute("tarjetas", tarjetas);
        return "alumno/comprar";
    }

    // Procesar compra (matrícula)
    @PostMapping("/comprar/{cursoId}")
    public String procesarCompra(@PathVariable Long cursoId,
                                  @SessionAttribute(name = "alumnoId", required = false) Long alumnoId) {
        if (alumnoId == null) {
            return "redirect:/login";
        }

        if (!matriculaDAO.estaMatriculado(alumnoId, cursoId)) {
            matriculaDAO.matricular(alumnoId, cursoId);
        }

        return "redirect:/alumno/mis-cursos";
    }

    // Ver progreso
    @GetMapping("/progreso")
    public String verProgreso(@SessionAttribute(name = "alumnoId", required = false) Long alumnoId, Model model) {
        if (alumnoId == null) {
            return "redirect:/login";
        }

        List<Curso> cursos = matriculaDAO.getCursosByAlumno(alumnoId);
        model.addAttribute("cursos", cursos);
        return "alumno/progreso";
    }
}
