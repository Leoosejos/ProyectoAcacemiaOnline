
package com.ilerna.AcademiaCursos.service;

import com.ilerna.AcademiaCursos.model.Categoria;
import java.util.List;

public interface CategoriaService {
    void guardar(Categoria categoria);
    void actualizar(Categoria categoria);
    void eliminar(Long id);
    Categoria obtenerPorId(Long id);
    Categoria obtenerPorSlug(String slug);
    List<Categoria> listarTodas();
    int contarCursos(Long categoriaId);
}

