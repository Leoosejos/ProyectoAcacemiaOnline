package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.Categoria;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoriaDAOJdbc {

    private Connection getConnection() {
        return Conexion.getInstancia().getConnection();
    }

    // CREATE - Guardar una nueva categoría
    public void guardar(Categoria categoria) {
        String sql = "INSERT INTO categorias (nombre, descripcion, slug) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, categoria.getNombre());
            pstmt.setString(2, categoria.getDescripcion());
            pstmt.setString(3, categoria.getSlug());
            pstmt.executeUpdate();
            System.out.println("✅ Categoría guardada correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al guardar la categoría.");
            e.printStackTrace();
        }
    }

    // READ - Obtener categoría por ID
    public Categoria obtenerPorId(Long id) {
        String sql = "SELECT * FROM categorias WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearCategoria(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener categoría por ID.");
            e.printStackTrace();
        }
        return null;
    }

    // READ - Obtener categoría por slug (para SEO)
    public Categoria obtenerPorSlug(String slug) {
        String sql = "SELECT * FROM categorias WHERE slug = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, slug);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearCategoria(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener categoría por slug.");
            e.printStackTrace();
        }
        return null;
    }

    // READ - Obtener todas las categorías
    public List<Categoria> listarTodas() {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categorias ORDER BY nombre ASC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearCategoria(rs));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar categorías.");
            e.printStackTrace();
        }
        return lista;
    }

    // UPDATE - Actualizar una categoría
    public void actualizar(Categoria categoria) {
        String sql = "UPDATE categorias SET nombre = ?, descripcion = ?, slug = ? WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, categoria.getNombre());
            pstmt.setString(2, categoria.getDescripcion());
            pstmt.setString(3, categoria.getSlug());
            pstmt.setLong(4, categoria.getId());
            pstmt.executeUpdate();
            System.out.println("✅ Categoría actualizada correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar la categoría.");
            e.printStackTrace();
        }
    }

    // DELETE - Eliminar una categoría
    public void eliminar(Long id) {
        String sql = "DELETE FROM categorias WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
            System.out.println("✅ Categoría eliminada correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar la categoría.");
            e.printStackTrace();
        }
    }

    // HELPER - Mapear ResultSet a Categoria
    private Categoria mapearCategoria(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String nombre = rs.getString("nombre");
        String descripcion = rs.getString("descripcion");
        String slug = rs.getString("slug");

        return new Categoria(id, nombre, descripcion, slug);
    }

    // HELPER - Contar cursos en una categoría
    public int contarCursosPorCategoria(Long categoriaId) {
        String sql = "SELECT COUNT(*) FROM cursos WHERE categoria_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, categoriaId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al contar cursos por categoría.");
            e.printStackTrace();
        }
        return 0;
    }
}

