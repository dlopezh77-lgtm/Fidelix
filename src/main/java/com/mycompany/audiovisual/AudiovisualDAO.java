package com.mycompany.audiovisual;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AudiovisualDAO {

    private static String validarTabla(String tipo) {
        switch (tipo) {
            case "pelicula":
            case "documental":
            case "serie":
                return tipo;
            default:
                throw new IllegalArgumentException("Tipo invalido");
        }
    }

    public static boolean crear(String tipo, String titulo,
            int anio, String genero) throws SQLException {

        String sql = "INSERT INTO " + validarTabla(tipo)
                + " (titulo, anio, genero) VALUES (?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setInt(2, anio);
            ps.setString(3, genero);

            return ps.executeUpdate() > 0;
        }
    }

    public static String consultar(String tipo) throws SQLException {

        String sql = "SELECT * FROM " + validarTabla(tipo)
                + " ORDER BY id";

        StringBuilder resultado = new StringBuilder();

        try (Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                resultado.append(rs.getInt("id")).append(" | ")
                        .append(rs.getString("titulo")).append(" | ")
                        .append(rs.getInt("anio")).append(" | ")
                        .append(rs.getString("genero")).append(" ; ");
            }
        }

        return resultado.toString();
    }

    public static boolean actualizar(String tipo, int id,
            String titulo, int anio, String genero) throws SQLException {

        String sql = "UPDATE " + validarTabla(tipo)
                + " SET titulo = ?, anio = ?, genero = ? WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setInt(2, anio);
            ps.setString(3, genero);
            ps.setInt(4, id);

            return ps.executeUpdate() > 0;
        }
    }

    public static boolean eliminar(String tipo, int id)
            throws SQLException {

        String sql = "DELETE FROM " + validarTabla(tipo)
                + " WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}