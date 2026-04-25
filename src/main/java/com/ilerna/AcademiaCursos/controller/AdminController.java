package com.ilerna.AcademiaCursos.controller;

import com.ilerna.AcademiaCursos.model.Categoria;
import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.Leccion;
import com.ilerna.AcademiaCursos.model.Usuario;
import com.ilerna.AcademiaCursos.model.Compra;
import com.ilerna.AcademiaCursos.repository.LeccionDAOJdbc;
import com.ilerna.AcademiaCursos.repository.AlumnoDAOJdbc;
import com.ilerna.AcademiaCursos.repository.MatriculaDAOJdbc;
import com.ilerna.AcademiaCursos.service.CursoService;
import com.ilerna.AcademiaCursos.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private LeccionDAOJdbc leccionDAO;

    @Autowired
    private AlumnoDAOJdbc alumnoDAO;

    @Autowired
    private MatriculaDAOJdbc matriculaDAO;

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        int totalCursos = cursoService.listarTodos().size();
        int totalAlumnos = alumnoDAO.listarTodos().size();
        int totalMatriculas = matriculaDAO.contarTotalMatriculas();
        model.addAttribute("totalCursos", totalCursos);
        model.addAttribute("totalAlumnos", totalAlumnos);
        model.addAttribute("totalMatriculas", totalMatriculas);
        return "admin/dashboard";
    }

    // Compras (matriculas)
    @GetMapping("/compras")
    public String verCompras(Model model) {
        List<Compra> compras = matriculaDAO.listarTodasConInfo();
        model.addAttribute("compras", compras);
        return "admin/compras";
    }

    // Listar alumnos
    @GetMapping("/alumnos")
    public String listarAlumnos(Model model) {
        List<Usuario> alumnos = alumnoDAO.listarTodos();
        model.addAttribute("alumnos", alumnos);
        return "admin/alumnos";
    }

    // ========== CURSOS ==========

    // Listar cursos (admin)
    @GetMapping("/cursos")
    public String listarCursos(Model model) {
        List<Curso> cursos = cursoService.listarTodos();
        model.addAttribute("cursos", cursos);
        return "admin/cursos/index";
    }

    // Formulario para crear curso
    @GetMapping("/cursos/crear")
    public String formularioCurso(Model model) {
        List<Categoria> categorias = categoriaService.listarTodas();
        model.addAttribute("curso", new Curso());
        model.addAttribute("categorias", categorias);
        return "admin/cursos/form";
    }

    // Formulario para editar curso
    @GetMapping("/cursos/{id}/editar")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Curso curso = cursoService.obtenerPorId(id);
        if (curso == null) {
            return "redirect:/admin/cursos";
        }
        List<Categoria> categorias = categoriaService.listarTodas();
        model.addAttribute("curso", curso);
        model.addAttribute("categorias", categorias);
        return "admin/cursos/form";
    }

    // Guardar curso
    @PostMapping("/cursos/guardar")
    public String guardarCurso(@ModelAttribute Curso curso) {
        if (curso.getId() == null) {
            cursoService.guardar(curso);
        } else {
            cursoService.actualizar(curso);
        }
        return "redirect:/admin/cursos";
    }

    // Eliminar curso
    @GetMapping("/cursos/{id}/eliminar")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.eliminar(id);
        return "redirect:/admin/cursos";
    }

    // ========== LECCIONES ==========

    // Listar lecciones de un curso
    @GetMapping("/cursos/{cursoId}/lecciones")
    public String listarLecciones(@PathVariable Long cursoId, Model model) {
        Curso curso = cursoService.obtenerPorId(cursoId);
        if (curso == null) {
            return "redirect:/admin/cursos";
        }
        List<Leccion> lecciones = cursoService.obtenerLecciones(cursoId);
        model.addAttribute("curso", curso);
        model.addAttribute("lecciones", lecciones);
        return "admin/lecciones/index";
    }

    // Formulario para crear lección
    @GetMapping("/cursos/{cursoId}/lecciones/crear")
    public String formularioLeccion(@PathVariable Long cursoId, Model model) {
        Curso curso = cursoService.obtenerPorId(cursoId);
        if (curso == null) {
            return "redirect:/admin/cursos";
        }
        model.addAttribute("leccion", new Leccion());
        model.addAttribute("curso", curso);
        return "admin/lecciones/form";
    }

    // Formulario para editar lección
    @GetMapping("/lecciones/{id}/editar")
    public String formularioEditarLeccion(@PathVariable Long id, Model model) {
        Leccion leccion = leccionDAO.obtenerPorId(id);
        if (leccion == null) {
            return "redirect:/admin/cursos";
        }
        Curso curso = cursoService.obtenerPorId(leccion.getCursoId());
        model.addAttribute("leccion", leccion);
        model.addAttribute("curso", curso);
        return "admin/lecciones/form";
    }

    // Guardar lección
    @PostMapping("/lecciones/guardar")
    public String guardarLeccion(@ModelAttribute Leccion leccion) {
        if (leccion.getId() == null) {
            leccionDAO.guardar(leccion);
        } else {
            leccionDAO.actualizar(leccion);
        }
        return "redirect:/admin/cursos/" + leccion.getCursoId() + "/lecciones";
    }

    // Eliminar lección
    @GetMapping("/lecciones/{id}/eliminar")
    public String eliminarLeccion(@PathVariable Long id) {
        Leccion leccion = leccionDAO.obtenerPorId(id);
        if (leccion == null) {
            return "redirect:/admin/cursos";
        }
        Long cursoId = leccion.getCursoId();
        leccionDAO.eliminar(id);
        return "redirect:/admin/cursos/" + cursoId + "/lecciones";
    }

    // ========== CATEGORÍAS ==========

    // Listar categorías
    @GetMapping("/categorias")
    public String listarCategorias(Model model) {
        List<Categoria> categorias = categoriaService.listarTodas();
        model.addAttribute("categorias", categorias);
        return "admin/categorias/index";
    }

    // Formulario para crear categoría
    @GetMapping("/categorias/crear")
    public String formularioCategoria(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "admin/categorias/form";
    }

    // Formulario para editar categoría
    @GetMapping("/categorias/{id}/editar")
    public String formularioEditarCategoria(@PathVariable Long id, Model model) {
        Categoria categoria = categoriaService.obtenerPorId(id);
        if (categoria == null) {
            return "redirect:/admin/categorias";
        }
        model.addAttribute("categoria", categoria);
        return "admin/categorias/form";
    }

    // Guardar categoría
    @PostMapping("/categorias/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria) {
        if (categoria.getId() == null) {
            categoriaService.guardar(categoria);
        } else {
            categoriaService.actualizar(categoria);
        }
        return "redirect:/admin/categorias";
    }

    // Eliminar categoría
    @GetMapping("/categorias/{id}/eliminar")
    public String eliminarCategoria(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return "redirect:/admin/categorias";
    }
}
