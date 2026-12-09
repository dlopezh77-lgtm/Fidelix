package com.mycompany.audiovisual;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        try (Connection conexion = Conexion.conectar()) {
            System.out.println("Conexion exitosa con MySQL");
        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
            return;
        }

        java.awt.EventQueue.invokeLater(() -> {
            VentanaServidor ventana = new VentanaServidor();
            ventana.setVisible(true);
        });
    }
}