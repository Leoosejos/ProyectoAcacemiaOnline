package com.ilerna.AcademiaCursos.controller;

import com.ilerna.AcademiaCursos.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private CursoService cursoService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("cursosPopulares", cursoService.obtenerCursosMasPopulares(6));
        model.addAttribute("cursosRecientes", cursoService.listarRecientes(6));
        model.addAttribute("cursosEconomicos", cursoService.listarMasEconomicos(6));
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        // Página de login
        return "login";
    }

    @GetMapping("/logout")
    public String logout() {
        // Logout simple (la lógica principal está en AuthController)
        return "redirect:/";
    }
}
