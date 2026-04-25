package com.ilerna.AcademiaCursos.controller;

import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.TarjetaCredito;
import com.ilerna.AcademiaCursos.repository.MatriculaDAOJdbc;
import com.ilerna.AcademiaCursos.repository.TarjetaCreditoDAOJdbc;
import com.ilerna.AcademiaCursos.service.CursoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/carrito")
public class CartController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private MatriculaDAOJdbc matriculaDAO;

    @Autowired
    private TarjetaCreditoDAOJdbc tarjetaDAO;

    @SuppressWarnings("unchecked")
    private List<Long> getCarrito(HttpSession session) {
        List<Long> carrito = (List<Long>) session.getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute("carrito", carrito);
        }
        return carrito;
    }

    @GetMapping
    public String verCarrito(HttpSession session, Model model,
                              @SessionAttribute(name = "alumnoId", required = false) Long alumnoId) {
        List<Long> ids = getCarrito(session);
        List<Curso> cursos = new ArrayList<>();
        double total = 0;
        for (Long id : ids) {
            Curso c = cursoService.obtenerPorId(id);
            if (c != null) {
                cursos.add(c);
                total += c.getPrecio();
            }
        }
        List<TarjetaCredito> tarjetas = alumnoId != null
                ? tarjetaDAO.obtenerPorAlumno(alumnoId)
                : new ArrayList<>();

        model.addAttribute("cursos", cursos);
        model.addAttribute("total", total);
        model.addAttribute("tarjetas", tarjetas);
        return "alumno/carrito";
    }

    @GetMapping("/agregar/{cursoId}")
    public String agregar(@PathVariable Long cursoId,
                          HttpSession session,
                          @RequestHeader(value = "Referer", defaultValue = "/cursos") String referer) {
        List<Long> carrito = getCarrito(session);
        if (!carrito.contains(cursoId)) {
            carrito.add(cursoId);
        }
        return "redirect:" + referer;
    }

    @PostMapping("/eliminar/{cursoId}")
    public String eliminar(@PathVariable Long cursoId, HttpSession session) {
        getCarrito(session).remove(cursoId);
        return "redirect:/carrito";
    }

    @PostMapping("/checkout")
    public String checkout(HttpSession session,
                           @SessionAttribute(name = "alumnoId", required = false) Long alumnoId) {
        if (alumnoId == null) {
            return "redirect:/login";
        }
        List<Long> carrito = getCarrito(session);
        for (Long cursoId : new ArrayList<>(carrito)) {
            if (!matriculaDAO.estaMatriculado(alumnoId, cursoId)) {
                matriculaDAO.matricular(alumnoId, cursoId);
            }
        }
        carrito.clear();
        return "redirect:/alumno/mis-cursos";
    }
}