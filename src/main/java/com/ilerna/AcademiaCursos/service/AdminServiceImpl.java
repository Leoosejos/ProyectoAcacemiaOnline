package com.ilerna.AcademiaCursos.service;

import com.ilerna.AcademiaCursos.model.Admin;
import com.ilerna.AcademiaCursos.repository.AdminDAOJdbc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl {

    @Autowired
    private AdminDAOJdbc adminDAO;

    public Admin obtenerPorEmail(String email) {
        if (email == null || email.isEmpty()) {
            System.err.println("❌ El email del admin no puede estar vacío.");
            return null;
        }
        return (Admin) adminDAO.obtenerPorEmail(email);
    }

    public Admin obtenerPorId(Long id) {
        if (id == null) {
            System.err.println("❌ El ID del admin no puede ser nulo.");
            return null;
        }
        return (Admin) adminDAO.obtenerPorId(id);
    }

    public void guardar(Admin admin) {
        if (admin.getNombre() == null || admin.getNombre().isEmpty() || 
            admin.getEmail() == null || admin.getEmail().isEmpty()) {
            System.err.println("❌ El admin debe tener nombre y email.");
            return;
        }
        adminDAO.guardar(admin);
    }
}
