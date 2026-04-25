package com.ilerna.AcademiaCursos.controller;

import com.ilerna.AcademiaCursos.model.Usuario;
import com.ilerna.AcademiaCursos.repository.AdminDAOJdbc;
import com.ilerna.AcademiaCursos.repository.AlumnoDAOJdbc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.WebRequest;

@Controller
public class AuthController {

    @Autowired
    private AdminDAOJdbc adminDAO;

    @Autowired
    private AlumnoDAOJdbc alumnoDAO;

    @PostMapping("/perform_login")
    public String performLogin(@RequestParam String email, @RequestParam String password, WebRequest request) {
        // Intentar login como admin
        Usuario usuario = adminDAO.obtenerPorEmail(email);
        String rol = "admin";
        if (usuario == null) {
            // Intentar como alumno
            usuario = alumnoDAO.obtenerPorEmail(email);
            rol = "alumno";
        }

        if (usuario != null && usuario.getPassword() != null && usuario.getPassword().equals(password)) {
            request.setAttribute("usuarioId",     usuario.getId(),      RequestAttributes.SCOPE_SESSION);
            request.setAttribute("usuarioNombre", usuario.getNombre(),   RequestAttributes.SCOPE_SESSION);
            request.setAttribute("usuarioEmail",  usuario.getEmail(),    RequestAttributes.SCOPE_SESSION);
            request.setAttribute("usuarioRol",    rol,                   RequestAttributes.SCOPE_SESSION);
            if (rol.equals("admin")) {
                return "redirect:/admin/dashboard";
            }
            // alumnoId solo para alumnos; los controladores de alumno dependen de este atributo
            request.setAttribute("alumnoId", usuario.getId(), RequestAttributes.SCOPE_SESSION);
            return "redirect:/alumno/mis-cursos";
        }

        // Login fallido
        request.setAttribute("loginError", "Credenciales inválidas", RequestAttributes.SCOPE_SESSION);
        return "redirect:/login";
    }

    @PostMapping("/perform_logout")
    public String performLogout(WebRequest request) {
        // Limpiar atributos de sesión que usamos
        request.removeAttribute("usuarioId", RequestAttributes.SCOPE_SESSION);
        request.removeAttribute("alumnoId", RequestAttributes.SCOPE_SESSION);
        request.removeAttribute("usuarioNombre", RequestAttributes.SCOPE_SESSION);
        request.removeAttribute("usuarioEmail", RequestAttributes.SCOPE_SESSION);
        request.removeAttribute("usuarioRol", RequestAttributes.SCOPE_SESSION);
        request.removeAttribute("loginError", RequestAttributes.SCOPE_SESSION);
        return "redirect:/";
    }
}


