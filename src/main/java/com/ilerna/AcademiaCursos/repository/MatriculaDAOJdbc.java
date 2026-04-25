package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.Alumno;
import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.Compra;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class MatriculaDAOJdbc {

    private Connection getConnection() {
        return Conexion.getInstancia().getConnection();
    }

    public void matricular(Long alumnoId, Long cursoId) {
        String sql = "INSERT INTO matriculas (alumno_id, curso_id) VALUES (?, ?)";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, cursoId);
            pstmt.executeUpdate();
            System.out.println("✅ Alumno matriculado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al matricular al alumno.");
            e.printStackTrace();
        }
    }

    public void desmatricular(Long alumnoId, Long cursoId) {
        String sql = "DELETE FROM matriculas WHERE alumno_id = ? AND curso_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, cursoId);
            pstmt.executeUpdate();
            System.out.println("✅ Alumno desmatriculado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al desmatricular al alumno.");
            e.printStackTrace();
        }
    }

    public boolean estaMatriculado(Long alumnoId, Long cursoId) {
        String sql = "SELECT COUNT(*) FROM matriculas WHERE alumno_id = ? AND curso_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al comprobar matrícula.");
            e.printStackTrace();
        }
        return false;
    }

    public List<Alumno> getAlumnosByCurso(Long cursoId) {
        List<Alumno> alumnos = new ArrayList<>();
        String sql = "SELECT u.id, u.nombre, u.email, u.password FROM usuarios u " +
                "JOIN alumnos a ON u.id = a.id " +
                "JOIN matriculas m ON a.id = m.alumno_id " +
                "WHERE m.curso_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Alumno alumno = new Alumno();
                    alumno.setId(rs.getLong("id"));
                    alumno.setNombre(rs.getString("nombre"));
                    alumno.setEmail(rs.getString("email"));
                    alumno.setPassword(rs.getString("password"));
                    alumnos.add(alumno);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener alumnos del curso.");
            e.printStackTrace();
        }
        return alumnos;
    }

    // HELPER - Obtener cursos en los que un alumno está matriculado
    public List<Curso> getCursosByAlumno(Long alumnoId) {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT c.* FROM cursos c " +
                "JOIN matriculas m ON c.id = m.curso_id " +
                "WHERE m.alumno_id = ? ORDER BY c.titulo ASC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Curso curso = new Curso();
                    curso.setId(rs.getLong("id"));
                    curso.setTitulo(rs.getString("titulo"));
                    curso.setDescripcion(rs.getString("descripcion"));
                    curso.setPrecio(rs.getDouble("precio"));
                    curso.setImagen(rs.getString("imagen"));
                    Long categoriaId = rs.getLong("categoria_id");
                    if (!rs.wasNull()) {
                        curso.setCategoriaId(categoriaId);
                    }
                    cursos.add(curso);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener cursos del alumno.");
            e.printStackTrace();
        }
        return cursos;
    }

    // HELPER - Contar cursos en los que un alumno está matriculado
    public int contarCursosAlumno(Long alumnoId) {
        String sql = "SELECT COUNT(*) FROM matriculas WHERE alumno_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al contar cursos del alumno.");
            e.printStackTrace();
        }
        return 0;
    }

    // HELPER - Obtener fecha de matriculación
    public java.util.Date obtenerFechaMatricula(Long alumnoId, Long cursoId) {
        String sql = "SELECT fecha_matricula FROM matriculas WHERE alumno_id = ? AND curso_id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            pstmt.setLong(2, cursoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Timestamp timestamp = rs.getTimestamp("fecha_matricula");
                    if (timestamp != null) {
                        return new java.util.Date(timestamp.getTime());
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener fecha de matriculación.");
            e.printStackTrace();
        }
        return null;
    }

    // Nuevo: contar total de matrículas
    public int contarTotalMatriculas() {
        String sql = "SELECT COUNT(*) FROM matriculas";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("❌ Error al contar matrículas.");
            e.printStackTrace();
        }
        return 0;
    }

    // Nuevo: listar todas las compras con info básica
    public List<Compra> listarTodasConInfo() {
        List<Compra> lista = new ArrayList<>();
        String sql = "SELECT m.id AS id, u.nombre AS alumno, c.titulo AS curso, m.fecha_matricula AS fecha " +
                "FROM matriculas m " +
                "JOIN alumnos a ON a.id = m.alumno_id " +
                "JOIN usuarios u ON u.id = a.id " +
                "JOIN cursos c ON c.id = m.curso_id " +
                "ORDER BY m.fecha_matricula DESC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Compra comp = new Compra();
                comp.setId(rs.getLong("id"));
                comp.setAlumnoNombre(rs.getString("alumno"));
                comp.setCursoTitulo(rs.getString("curso"));
                Timestamp ts = rs.getTimestamp("fecha");
                if (ts != null) comp.setFecha(new java.util.Date(ts.getTime()));
                lista.add(comp);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al listar compras con info.");
            e.printStackTrace();
        }
        return lista;
    }

}
