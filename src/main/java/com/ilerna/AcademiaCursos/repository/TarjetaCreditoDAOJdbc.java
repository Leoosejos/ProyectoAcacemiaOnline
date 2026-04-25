package com.ilerna.AcademiaCursos.repository;

import com.ilerna.AcademiaCursos.model.TarjetaCredito;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TarjetaCreditoDAOJdbc {

    private Connection getConnection() {
        return Conexion.getInstancia().getConnection();
    }

    public void guardar(TarjetaCredito tarjeta) {
        String sql = "INSERT INTO tarjetas_credito (alumno_id, numero_tarjeta, nombre_titular, fecha_vencimiento, cvv) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, tarjeta.getAlumnoId());
            pstmt.setString(2, tarjeta.getNumeroTarjeta());
            pstmt.setString(3, tarjeta.getNombreTitular());
            pstmt.setString(4, tarjeta.getFechaVencimiento());
            pstmt.setString(5, tarjeta.getCvv());
            pstmt.executeUpdate();
            System.out.println("✅ Tarjeta de crédito guardada correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al guardar la tarjeta de crédito.");
            e.printStackTrace();
        }
    }

    public TarjetaCredito obtenerPorId(Long id) {
        String sql = "SELECT * FROM tarjetas_credito WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapearTarjeta(rs);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener tarjeta de crédito por ID.");
            e.printStackTrace();
        }
        return null;
    }

    public List<TarjetaCredito> obtenerPorAlumno(Long alumnoId) {
        List<TarjetaCredito> lista = new ArrayList<>();
        String sql = "SELECT * FROM tarjetas_credito WHERE alumno_id = ? ORDER BY created_at DESC";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, alumnoId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearTarjeta(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener tarjetas del alumno.");
            e.printStackTrace();
        }
        return lista;
    }

    public void eliminar(Long id) {
        String sql = "DELETE FROM tarjetas_credito WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
            System.out.println("✅ Tarjeta de crédito eliminada correctamente.");
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar la tarjeta de crédito.");
            e.printStackTrace();
        }
    }

    private TarjetaCredito mapearTarjeta(ResultSet rs) throws SQLException {
        TarjetaCredito tarjeta = new TarjetaCredito();
        tarjeta.setId(rs.getLong("id"));
        tarjeta.setAlumnoId(rs.getLong("alumno_id"));
        tarjeta.setNumeroTarjeta(rs.getString("numero_tarjeta"));
        tarjeta.setNombreTitular(rs.getString("nombre_titular"));
        tarjeta.setFechaVencimiento(rs.getString("fecha_vencimiento"));
        tarjeta.setCvv(rs.getString("cvv"));
        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) tarjeta.setCreatedAt(new java.util.Date(ts.getTime()));
        return tarjeta;
    }
}

