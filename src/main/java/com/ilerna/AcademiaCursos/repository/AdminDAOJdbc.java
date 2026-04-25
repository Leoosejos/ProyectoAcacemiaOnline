package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.Admin;
import com.ilerna.AcademiaCursos.model.Usuario;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Qualifier("adminDAO")
public class AdminDAOJdbc implements UsuarioDAO {

    private Connection getConnection() {
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public void guardar(Usuario usuario) {
        String sqlUsuario = "INSERT INTO usuarios (nombre, email, password, tipo) VALUES (?, ?, ?, 'admin')";
        String sqlAdmin = "INSERT INTO admins (id) VALUES (?)";
        try (PreparedStatement pstmtUsuario = getConnection().prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
            pstmtUsuario.setString(1, usuario.getNombre());
            pstmtUsuario.setString(2, usuario.getEmail());
            pstmtUsuario.setString(3, usuario.getPassword());
            pstmtUsuario.executeUpdate();
            
            try (ResultSet generatedKeys = pstmtUsuario.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    Long adminId = generatedKeys.getLong(1);
                    try (PreparedStatement pstmtAdmin = getConnection().prepareStatement(sqlAdmin)) {
                        pstmtAdmin.setLong(1, adminId);
                        pstmtAdmin.executeUpdate();
                    }
                }
            }
            System.out.println("✅ Admin guardado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al guardar el admin.");
            e.printStackTrace();
        }
    }

    @Override
    public void actualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombre = ?, email = ?, password = ? WHERE id = ? AND tipo = 'admin'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, usuario.getNombre());
            pstmt.setString(2, usuario.getEmail());
            pstmt.setString(3, usuario.getPassword());
            pstmt.setLong(4, usuario.getId());
            pstmt.executeUpdate();
            System.out.println("✅ Admin actualizado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar el admin.");
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(Long id) {
        String sql = "DELETE FROM usuarios WHERE id = ? AND tipo = 'admin'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
            System.out.println("✅ Admin eliminado correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar el admin.");
            e.printStackTrace();
        }
    }

    @Override
    public Usuario obtenerPorId(Long id) {
        String sql = "SELECT * FROM usuarios WHERE id = ? AND tipo = 'admin'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener admin por ID.");
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Usuario obtenerPorEmail(String email) {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND tipo = 'admin'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener admin por email.");
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE tipo = 'admin'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.err.println("❌ Error al listar admins.");
            e.printStackTrace();
        }
        return lista;
    }

    private Admin mapear(ResultSet rs) throws SQLException {
        Admin admin = new Admin();
        admin.setId(rs.getLong("id"));
        admin.setNombre(rs.getString("nombre"));
        admin.setEmail(rs.getString("email"));
        admin.setPassword(rs.getString("password"));
        return admin;
    }
}