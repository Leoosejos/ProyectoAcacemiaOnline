package com.ilerna.AcademiaCursos.repository;

import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProgresoDAOJdbc {

    private Connection getConnection() {
        return Conexion.getInstancia().getConnection();
    }

    public void marcarCompletada(Long alumnoId, Long leccionId) {
        String sql = "INSERT IGNORE INTO progreso (alumno_id, leccion_id) VALUES (?, ?)";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, leccionId);
            pstmt.executeUpdate();
            System.out.println("✅ Lección marcada como completada.");
        } catch (SQLException e) {
            System.err.println("❌ Error al marcar lección como completada.");
            e.printStackTrace();
        }
    }

    public void desmarcarCompletada(Long alumnoId, Long leccionId) {
        String sql = "DELETE FROM progreso WHERE alumno_id = ? AND leccion_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, leccionId);
            pstmt.executeUpdate();
            System.out.println("✅ Lección desmarcada.");
        } catch (SQLException e) {
            System.err.println("❌ Error al desmarcar lección.");
            e.printStackTrace();
        }
    }

    public boolean estaCompletada(Long alumnoId, Long leccionId) {
        String sql = "SELECT COUNT(*) FROM progreso WHERE alumno_id = ? AND leccion_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, leccionId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al comprobar progreso.");
            e.printStackTrace();
        }
        return false;
    }

    // Devuelve los IDs de las lecciones completadas por un alumno en un curso
    public List<Long> getLeccionesCompletadas(Long alumnoId, Long cursoId) {
        List<Long> ids = new ArrayList<>();
        String sql = "SELECT p.leccion_id FROM progreso p " +
                "JOIN lecciones l ON p.leccion_id = l.id " +
                "WHERE p.alumno_id = ? AND l.curso_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) ids.add(rs.getLong("leccion_id"));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener lecciones completadas.");
            e.printStackTrace();
        }
        return ids;
    }

    // HELPER - Calcular porcentaje de progreso en un curso
    public double obtenerPorcentajeProgreso(Long alumnoId, Long cursoId) {
        String sql = "SELECT COUNT(*) as completadas FROM progreso p " +
                "JOIN lecciones l ON p.leccion_id = l.id " +
                "WHERE p.alumno_id = ? AND l.curso_id = ?";

        String sqlTotal = "SELECT COUNT(*) as total FROM lecciones WHERE curso_id = ?";

        try (PreparedStatement pstmt1 = getConnection().prepareStatement(sql)) {
            pstmt1.setLong(1, alumnoId);
            pstmt1.setLong(2, cursoId);

            try (PreparedStatement pstmt2 = getConnection().prepareStatement(sqlTotal)) {
                pstmt2.setLong(1, cursoId);

                int completadas = 0;
                int total = 0;

                try (ResultSet rs1 = pstmt1.executeQuery()) {
                    if (rs1.next()) completadas = rs1.getInt("completadas");
                }

                try (ResultSet rs2 = pstmt2.executeQuery()) {
                    if (rs2.next()) total = rs2.getInt("total");
                }

                if (total == 0) return 0.0;
                return (completadas * 100.0) / total;
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al calcular porcentaje de progreso.");
            e.printStackTrace();
        }
        return 0.0;
    }

    // HELPER - Contar lecciones completadas en un curso
    public int contarLeccionesCompletadas(Long alumnoId, Long cursoId) {
        String sql = "SELECT COUNT(*) FROM progreso p " +
                "JOIN lecciones l ON p.leccion_id = l.id " +
                "WHERE p.alumno_id = ? AND l.curso_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al contar lecciones completadas.");
            e.printStackTrace();
        }
        return 0;
    }
}
