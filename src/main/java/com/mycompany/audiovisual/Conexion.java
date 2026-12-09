package com.mycompany.audiovisual;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = 
            "jdbc:mysql://127.0.0.1:3307/fideflix";

    private static final String USUARIO = "root";

    public static Connection conectar() throws SQLException {
        
        System.out.println("Variable configurada: " +
        (System.getenv("FIDEFLIX_DB_PASSWORD") != null));
        
        
        return DriverManager.getConnection(
                URL, USUARIO, System.getenv("FIDEFLIX_DB_PASSWORD"));
    }
}