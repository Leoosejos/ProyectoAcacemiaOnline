package com.ilerna.AcademiaCursos.service;

import com.ilerna.AcademiaCursos.model.Categoria;
import com.ilerna.AcademiaCursos.repository.CategoriaDAOJdbc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaDAOJdbc categoriaDAO;

    @Override
    public void guardar(Categoria categoria) {
        if (categoria.getNombre() == null || categoria.getNombre().isEmpty()) {
            System.err.println("❌ El nombre de la categoría no puede estar vacío.");
            return;
        }
        if (categoria.getSlug() == null || categoria.getSlug().isEmpty()) {
            categoria.setSlug(generarSlug(categoria.getNombre()));
        }
        categoriaDAO.guardar(categoria);
    }

    @Override
    public void actualizar(Categoria categoria) {
        if (categoria.getId() == null || categoria.getNombre() == null || categoria.getNombre().isEmpty()) {
            System.err.println("❌ Datos inválidos para actualizar la categoría.");
            return;
        }
        if (categoria.getSlug() == null || categoria.getSlug().isEmpty()) {
            categoria.setSlug(generarSlug(categoria.getNombre()));
        }
        categoriaDAO.actualizar(categoria);
    }

    @Override
    public void eliminar(Long id) {
        if (id == null) {
            System.err.println("❌ El ID de la categoría no puede ser nulo.");
            return;
        }
        categoriaDAO.eliminar(id);
    }

    @Override
    public Categoria obtenerPorId(Long id) {
        if (id == null) {
            System.err.println("❌ El ID de la categoría no puede ser nulo.");
            return null;
        }
        return categoriaDAO.obtenerPorId(id);
    }

    @Override
    public Categoria obtenerPorSlug(String slug) {
        if (slug == null || slug.isEmpty()) {
            System.err.println("❌ El slug no puede estar vacío.");
            return null;
        }
        return categoriaDAO.obtenerPorSlug(slug);
    }

    @Override
    public List<Categoria> listarTodas() {
        return categoriaDAO.listarTodas();
    }

    @Override
    public int contarCursos(Long categoriaId) {
        if (categoriaId == null) {
            System.err.println("❌ El ID de la categoría no puede ser nulo.");
            return 0;
        }
        return categoriaDAO.contarCursosPorCategoria(categoriaId);
    }

    // HELPER - Generar slug a partir del nombre
    private String generarSlug(String nombre) {
        return nombre.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }
}

