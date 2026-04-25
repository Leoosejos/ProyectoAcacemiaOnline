package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.Leccion;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Qualifier("cursoDAO")
public class CursoDAOJdbc implements CursoDAO {

    private Connection getConnection() {
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public void guardar(Curso curso) {
        String sql = "INSERT INTO cursos (titulo, descripcion, precio, imagen, categoria_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, curso.getTitulo());
            pstmt.setString(2, curso.getDescripcion());
            pstmt.setDouble(3, curso.getPrecio());
            pstmt.setString(4, curso.getImagen());
            pstmt.setObject(5, curso.getCategoriaId());
            pstmt.executeUpdate();
            System.out.println("✅ Curso guardado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al guardar el curso.");
            e.printStackTrace();
        }
    }

    @Override
    public void actualizar(Curso curso) {
        String sql = "UPDATE cursos SET titulo = ?, descripcion = ?, precio = ?, imagen = ?, categoria_id = ? WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, curso.getTitulo());
            pstmt.setString(2, curso.getDescripcion());
            pstmt.setDouble(3, curso.getPrecio());
            pstmt.setString(4, curso.getImagen());
            pstmt.setObject(5, curso.getCategoriaId());
            pstmt.setLong(6, curso.getId());
            pstmt.executeUpdate();
            System.out.println("✅ Curso actualizado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar el curso.");
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(Long id) {
        String sql = "DELETE FROM cursos WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
            System.out.println("✅ Curso eliminado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar el curso.");
            e.printStackTrace();
        }
    }

    @Override
    public Curso obtenerPorId(Long id) {
        String sql = SELECT_CON_CATEGORIA + "WHERE c.id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapearCurso(rs);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener curso por ID.");
            e.printStackTrace();
        }
        return null;
    }

    // Método extra: lecciones de un curso ordenadas
    public List<Leccion> getLeccionesByCurso(Long cursoId) {
        List<Leccion> lecciones = new ArrayList<>();
        String sql = "SELECT * FROM lecciones WHERE curso_id = ? ORDER BY orden ASC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Leccion l = new Leccion();
                    l.setId(rs.getLong("id"));
                    l.setTitulo(rs.getString("titulo"));
                    l.setUrlVideo(rs.getString("url_video"));
                    l.setOrden(rs.getInt("orden"));
                    l.setCursoId(rs.getLong("curso_id"));
                    lecciones.add(l);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener lecciones del curso.");
            e.printStackTrace();
        }
        return lecciones;
    }

    private Curso mapearCurso(ResultSet rs) throws SQLException {
        Curso curso = new Curso();
        curso.setId(rs.getLong("id"));
        curso.setTitulo(rs.getString("titulo"));
        curso.setDescripcion(rs.getString("descripcion"));
        curso.setPrecio(rs.getDouble("precio"));
        curso.setImagen(rs.getString("imagen"));
        Long categoriaId = rs.getLong("categoria_id");
        if (rs.wasNull()) {
            curso.setCategoriaId(null);
        } else {
            curso.setCategoriaId(categoriaId);
        }
        try { curso.setCategoriaNombre(rs.getString("categoria_nombre")); } catch (SQLException ignored) {}
        return curso;
    }

    private static final String SELECT_CON_CATEGORIA =
        "SELECT c.*, cat.nombre AS categoria_nombre " +
        "FROM cursos c LEFT JOIN categorias cat ON c.categoria_id = cat.id ";

    @Override
    public List<Curso> listarTodos() {
        List<Curso> lista = new ArrayList<>();
        String sql = SELECT_CON_CATEGORIA + "ORDER BY c.titulo ASC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) lista.add(mapearCurso(rs));
        } catch (SQLException e) {
            System.err.println("❌ Error al listar cursos.");
            e.printStackTrace();
        }
        return lista;
    }

    // HELPER - Obtener cursos por categoría
    public List<Curso> obtenerPorCategoria(Long categoriaId) {
        List<Curso> lista = new ArrayList<>();
        String sql = SELECT_CON_CATEGORIA + "WHERE c.categoria_id = ? ORDER BY c.titulo ASC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, categoriaId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) lista.add(mapearCurso(rs));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener cursos por categoría.");
            e.printStackTrace();
        }
        return lista;
    }

    // HELPER - Obtener cursos más valorados (por cantidad de matriculados)
    public List<Curso> obtenerCursosMasPopulares(int limite) {
        List<Curso> lista = new ArrayList<>();
        String sql = SELECT_CON_CATEGORIA +
            "LEFT JOIN matriculas m ON c.id = m.curso_id " +
            "GROUP BY c.id, cat.nombre ORDER BY COUNT(m.id) DESC LIMIT ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, limite);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) lista.add(mapearCurso(rs));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener cursos más populares.");
            e.printStackTrace();
        }
        return lista;
    }

    public List<Curso> listarMasEconomicos(int limite) {
        List<Curso> lista = new ArrayList<>();
        String sql = SELECT_CON_CATEGORIA + "ORDER BY c.precio ASC LIMIT ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, limite);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) lista.add(mapearCurso(rs));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener cursos más económicos.");
            e.printStackTrace();
        }
        return lista;
    }

    public List<Curso> listarRecientes(int limite) {
        List<Curso> lista = new ArrayList<>();
        String sql = SELECT_CON_CATEGORIA + "ORDER BY c.created_at DESC LIMIT ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, limite);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) lista.add(mapearCurso(rs));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener cursos recientes.");
            e.printStackTrace();
        }
        return lista;
    }

    // HELPER - Contar inscritos en un curso
    public int contarInscritos(Long cursoId) {
        String sql = "SELECT COUNT(*) FROM matriculas WHERE curso_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al contar inscritos.");
            e.printStackTrace();
        }
        return 0;
    }
}