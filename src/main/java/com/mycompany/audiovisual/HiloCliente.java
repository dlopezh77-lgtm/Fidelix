package com.mycompany.audiovisual;

import java.io.PrintStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;
import java.io.IOException;
import java.sql.SQLException;

public class HiloCliente implements Runnable {

    private Socket conexion;
    private int id;

    public HiloCliente(Socket conexion, int id) {
        this.conexion = conexion;
        this.id = id;
    }

    @Override
    public void run() {

        try {
            System.out.println("Atendiendo al cliente " + id);

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(conexion.getInputStream()));

            PrintStream salida = new PrintStream(
                    conexion.getOutputStream());

            String solicitud = entrada.readLine();
            String respuesta = "SOLICITUD_INVALIDA";

            if (solicitud != null) {

                String[] datos = solicitud.split("\\|", -1);

                System.out.println("Operacion: " + datos[0]);

                try {
                    switch (datos[0]) {

                        case "CREAR_USUARIO":
                            if (datos.length == 4) {
                                Usuario nuevoUsuario = new Usuario(
                                        datos[1], datos[2], datos[3]);

                                if (PersistenciaUsuarios.crearUsuario(nuevoUsuario)) {
                                    respuesta = "USUARIO_CREADO";
                                } else {
                                    respuesta = "USUARIO_EXISTENTE";
                                }
                            }
                            break;

                        case "INICIAR_SESION":
                            if (datos.length == 3) {
                                if (PersistenciaUsuarios.iniciarSesion(
                                        datos[1], datos[2])) {
                                    respuesta = "ACCESO_PERMITIDO";
                                } else {
                                    respuesta = "ACCESO_DENEGADO";
                                }
                            }
                            break;

                        case "CREAR_AUDIOVISUAL":
                            if (datos.length == 5) {
                                if (AudiovisualDAO.crear(
                                        datos[1],
                                        datos[2],
                                        Integer.parseInt(datos[3]),
                                        datos[4])) {
                                    respuesta = "REGISTRO_CREADO";
                                } else {
                                    respuesta = "ERROR_CREACION";
                                }
                            }
                            break;

                        case "CONSULTAR_AUDIOVISUAL":
                            if (datos.length == 2) {
                                respuesta = AudiovisualDAO.consultar(datos[1]);

                                if (respuesta.isEmpty()) {
                                    respuesta = "SIN_REGISTROS";
                                }
                            }
                            break;

                        case "ACTUALIZAR_AUDIOVISUAL":
                            if (datos.length == 6) {
                                if (AudiovisualDAO.actualizar(
                                        datos[1],
                                        Integer.parseInt(datos[2]),
                                        datos[3],
                                        Integer.parseInt(datos[4]),
                                        datos[5])) {
                                    respuesta = "REGISTRO_ACTUALIZADO";
                                } else {
                                    respuesta = "REGISTRO_NO_ENCONTRADO";
                                }
                            }
                            break;

                        case "ELIMINAR_AUDIOVISUAL":
                            if (datos.length == 3) {
                                if (AudiovisualDAO.eliminar(
                                        datos[1],
                                        Integer.parseInt(datos[2]))) {
                                    respuesta = "REGISTRO_ELIMINADO";
                                } else {
                                    respuesta = "REGISTRO_NO_ENCONTRADO";
                                }
                            }
                            break;

                        default:
                            respuesta = "SOLICITUD_INVALIDA";
                    }

                } catch (SQLException e) {
                    respuesta = "ERROR_BASE_DATOS";
                    System.out.println(e.getMessage());

                } catch (IllegalArgumentException e) {
                    respuesta = "DATOS_INVALIDOS";

                } catch (IOException | ClassNotFoundException e) {
                    respuesta = "ERROR_PERSISTENCIA";
                    System.out.println(e.getMessage());
                }
            }

            salida.println(respuesta);
            salida.flush();

            System.out.println("Cliente " + id + ": " + respuesta);

        } catch (IOException e) {
            System.out.println(e.getMessage());

        } finally {
            try {
                conexion.close();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}