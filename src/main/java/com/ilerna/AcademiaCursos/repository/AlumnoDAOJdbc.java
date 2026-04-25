package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.Alumno;
import com.ilerna.AcademiaCursos.model.Curso;
import com.ilerna.AcademiaCursos.model.Usuario;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Qualifier("alumnoDAO")
public class AlumnoDAOJdbc implements UsuarioDAO {

    private Connection getConnection() {
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public void guardar(Usuario usuario) {
        String sqlUsuario = "INSERT INTO usuarios (nombre, email, password, tipo) VALUES (?, ?, ?, 'alumno')";
        String sqlAlumno = "INSERT INTO alumnos (id) VALUES (?)";
        try (PreparedStatement pstmtUsuario = getConnection().prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
            pstmtUsuario.setString(1, usuario.getNombre());
            pstmtUsuario.setString(2, usuario.getEmail());
            pstmtUsuario.setString(3, usuario.getPassword());
            pstmtUsuario.executeUpdate();
            
            try (ResultSet generatedKeys = pstmtUsuario.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    Long alumnoId = generatedKeys.getLong(1);
                    try (PreparedStatement pstmtAlumno = getConnection().prepareStatement(sqlAlumno)) {
                        pstmtAlumno.setLong(1, alumnoId);
                        pstmtAlumno.executeUpdate();
                    }
                }
            }
            System.out.println("✅ Alumno guardado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al guardar el alumno.");
            e.printStackTrace();
        }
    }

    @Override
    public void actualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombre = ?, email = ?, password = ? WHERE id = ? AND tipo = 'alumno'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, usuario.getNombre());
            pstmt.setString(2, usuario.getEmail());
            pstmt.setString(3, usuario.getPassword());
            pstmt.setLong(4, usuario.getId());
            pstmt.executeUpdate();
            System.out.println("✅ Alumno actualizado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar el alumno.");
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(Long id) {
        String sql = "DELETE FROM usuarios WHERE id = ? AND tipo = 'alumno'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
            System.out.println("✅ Alumno eliminado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar el alumno.");
            e.printStackTrace();
        }
    }

    @Override
    public Usuario obtenerPorId(Long id) {
        String sql = "SELECT * FROM usuarios WHERE id = ? AND tipo = 'alumno'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener alumno por ID.");
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Usuario obtenerPorEmail(String email) {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND tipo = 'alumno'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener alumno por email.");
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE tipo = 'alumno'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("❌ Error al listar alumnos.");
            e.printStackTrace();
        }
        return lista;
    }

    // Método extra: cursos en los que está matriculado un alumno
    public List<Curso> getCursosByAlumno(Long alumnoId) {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT c.* FROM cursos c " +
                "JOIN matriculas m ON c.id = m.curso_id " +
                "WHERE m.alumno_id = ?";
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
                    cursos.add(curso);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener cursos del alumno.");
            e.printStackTrace();
        }
        return cursos;
    }

    private Alumno mapear(ResultSet rs) throws SQLException {
        Alumno alumno = new Alumno();
        alumno.setId(rs.getLong("id"));
        alumno.setNombre(rs.getString("nombre"));
        alumno.setEmail(rs.getString("email"));
        alumno.setPassword(rs.getString("password"));
        return alumno;
    }
}