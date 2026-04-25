package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.Leccion;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class LeccionDAOJdbc {

    private Connection getConnection() {
        return Conexion.getInstancia().getConnection();
    }

    // CREATE - Guardar una nueva lección
    public void guardar(Leccion leccion) {
        String sql = "INSERT INTO lecciones (titulo, url_video, orden, curso_id, ruta_materia) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, leccion.getTitulo());
            pstmt.setString(2, leccion.getUrlVideo());
            pstmt.setInt(3, leccion.getOrden());
            pstmt.setLong(4, leccion.getCursoId());
            pstmt.setString(5, leccion.getRutaMateria());
            pstmt.executeUpdate();
            System.out.println("✅ Lección guardada correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al guardar la lección.");
            e.printStackTrace();
        }
    }

    // READ - Obtener lección por ID
    public Leccion obtenerPorId(Long id) {
        String sql = "SELECT * FROM lecciones WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearLeccion(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener lección por ID.");
            e.printStackTrace();
        }
        return null;
    }

    // READ - Obtener todas las lecciones
    public List<Leccion> listarTodas() {
        List<Leccion> lista = new ArrayList<>();
        String sql = "SELECT * FROM lecciones ORDER BY orden ASC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearLeccion(rs));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar lecciones.");
            e.printStackTrace();
        }
        return lista;
    }

    // READ - Obtener lecciones por curso (ordenadas)
    public List<Leccion> obtenerPorCurso(Long cursoId) {
        List<Leccion> lista = new ArrayList<>();
        String sql = "SELECT * FROM lecciones WHERE curso_id = ? ORDER BY orden ASC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearLeccion(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener lecciones del curso.");
            e.printStackTrace();
        }
        return lista;
    }

    // UPDATE - Actualizar una lección
    public void actualizar(Leccion leccion) {
        String sql = "UPDATE lecciones SET titulo = ?, url_video = ?, orden = ?, curso_id = ?, ruta_materia = ? WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, leccion.getTitulo());
            pstmt.setString(2, leccion.getUrlVideo());
            pstmt.setInt(3, leccion.getOrden());
            pstmt.setLong(4, leccion.getCursoId());
            pstmt.setString(5, leccion.getRutaMateria());
            pstmt.setLong(6, leccion.getId());
            pstmt.executeUpdate();
            System.out.println("✅ Lección actualizada correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar la lección.");
            e.printStackTrace();
        }
    }

    // DELETE - Eliminar una lección
    public void eliminar(Long id) {
        String sql = "DELETE FROM lecciones WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
            System.out.println("✅ Lección eliminada correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar la lección.");
            e.printStackTrace();
        }
    }

    // HELPER - Mapear ResultSet a Leccion
    private Leccion mapearLeccion(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String titulo = rs.getString("titulo");
        String urlVideo = rs.getString("url_video");
        int orden = rs.getInt("orden");
        Long cursoId = rs.getLong("curso_id");

        Leccion leccion = new Leccion(id, titulo, urlVideo, orden, cursoId);
        try { leccion.setRutaMateria(rs.getString("ruta_materia")); } catch (SQLException ignored) {}
        return leccion;
    }

    // HELPER - Contar lecciones de un curso
    public int contarLeccionesPorCurso(Long cursoId) {
        String sql = "SELECT COUNT(*) FROM lecciones WHERE curso_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al contar lecciones.");
            e.printStackTrace();
        }
        return 0;
    }

    // HELPER - Obtener próxima lección del curso
    public Leccion obtenerSiguienteLeccion(Long cursoId, int ordenActual) {
        String sql = "SELECT * FROM lecciones WHERE curso_id = ? AND orden > ? ORDER BY orden ASC LIMIT 1";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, cursoId);
            pstmt.setInt(2, ordenActual);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearLeccion(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener siguiente lección.");
            e.printStackTrace();
        }
        return null;
    }

    // HELPER - Obtener lección anterior del curso
    public Leccion obtenerLeccionAnterior(Long cursoId, int ordenActual) {
        String sql = "SELECT * FROM lecciones WHERE curso_id = ? AND orden < ? ORDER BY orden DESC LIMIT 1";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, cursoId);
            pstmt.setInt(2, ordenActual);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapearLeccion(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener lección anterior.");
            e.printStackTrace();
        }
        return null;
    }
}
