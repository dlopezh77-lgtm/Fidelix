package com.mycompany.audiovisual;

import java.net.Socket;
import java.io.IOException;
import java.io.PrintStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Cliente {

    public String enviarSolicitud(String solicitud) throws IOException {

        try (Socket conexion = new Socket("localhost", 6000)) {

            conexion.setSoTimeout(5000);

            PrintStream salida = new PrintStream(
                    conexion.getOutputStream());

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(conexion.getInputStream()));

            salida.println(solicitud);
            salida.flush();

            return entrada.readLine();
        }
    }

    public String crearUsuario(String nombre, String correo,
            String contrasena) throws IOException {

        return enviarSolicitud("CREAR_USUARIO|" + nombre
                + "|" + correo + "|" + contrasena);
    }

    public String iniciarSesion(String nombre, String contrasena)
            throws IOException {

        return enviarSolicitud("INICIAR_SESION|" + nombre
                + "|" + contrasena);
    }

    public String crearAudiovisual(String tipo, String titulo,
            int anio, String genero) throws IOException {

        return enviarSolicitud("CREAR_AUDIOVISUAL|" + tipo
                + "|" + titulo + "|" + anio + "|" + genero);
    }

    public String consultarAudiovisual(String tipo)
            throws IOException {

        return enviarSolicitud("CONSULTAR_AUDIOVISUAL|" + tipo);
    }

    public String actualizarAudiovisual(String tipo, int id,
            String titulo, int anio, String genero)
            throws IOException {

        return enviarSolicitud("ACTUALIZAR_AUDIOVISUAL|" + tipo
                + "|" + id + "|" + titulo + "|" + anio
                + "|" + genero);
    }

    public String eliminarAudiovisual(String tipo, int id)
            throws IOException {

        return enviarSolicitud("ELIMINAR_AUDIOVISUAL|" + tipo
                + "|" + id);
    }
}