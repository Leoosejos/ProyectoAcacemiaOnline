package com.ilerna.AcademiaCursos.controller;

import com.ilerna.AcademiaCursos.model.Categoria;
import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.Leccion;
import com.ilerna.AcademiaCursos.service.CategoriaService;
import com.ilerna.AcademiaCursos.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private CategoriaService categoriaService;

    private void addCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.listarTodas());
    }

    @GetMapping
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarTodos());
        model.addAttribute("filtroActivo", "todos");
        addCategorias(model);
        return "cursos/index";
    }

    @GetMapping("/recientes")
    public String cursosRecientes(Model model) {
        model.addAttribute("cursos", cursoService.listarRecientes(50));
        model.addAttribute("filtroActivo", "recientes");
        model.addAttribute("tituloSeccion", "Cursos Recientes");
        addCategorias(model);
        return "cursos/index";
    }

    @GetMapping("/economicos")
    public String cursosEconomicos(Model model) {
        model.addAttribute("cursos", cursoService.listarMasEconomicos(50));
        model.addAttribute("filtroActivo", "economicos");
        model.addAttribute("tituloSeccion", "Más Económicos");
        addCategorias(model);
        return "cursos/index";
    }

    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Curso curso = cursoService.obtenerPorId(id);
        if (curso == null) return "redirect:/cursos";
        model.addAttribute("curso", curso);
        model.addAttribute("lecciones", cursoService.obtenerLecciones(id));
        model.addAttribute("inscritos", cursoService.contarInscritos(id));
        return "cursos/detalle";
    }

    @GetMapping("/categoria/{categoriaId}")
    public String cursosPorCategoria(@PathVariable Long categoriaId, Model model) {
        model.addAttribute("cursos", cursoService.obtenerPorCategoria(categoriaId));
        model.addAttribute("filtroActivo", "cat-" + categoriaId);
        addCategorias(model);
        Categoria cat = categoriaService.obtenerPorId(categoriaId);
        if (cat != null) model.addAttribute("tituloSeccion", cat.getNombre());
        return "cursos/index";
    }
}
