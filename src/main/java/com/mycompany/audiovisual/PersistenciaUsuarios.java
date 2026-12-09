package com.mycompany.audiovisual;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class PersistenciaUsuarios {

    private static final File archivo = new File("usuarios.dat");

    private static ArrayList<Usuario> cargar()
            throws IOException, ClassNotFoundException {

        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(archivo))) {

            return (ArrayList<Usuario>) entrada.readObject();
        }
    }

    private static void guardar(ArrayList<Usuario> usuarios)
            throws IOException {

        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream(archivo))) {

            salida.writeObject(usuarios);
        }
    }

    public static synchronized boolean crearUsuario(Usuario nuevo)
            throws IOException, ClassNotFoundException {

        ArrayList<Usuario> usuarios = cargar();

        for (Usuario usuario : usuarios) {

            if (usuario.getNombreUsuario().equals(
                    nuevo.getNombreUsuario())) {

                return false;
            }
        }

        usuarios.add(nuevo);

        Collections.sort(usuarios);

        guardar(usuarios);

        return true;
    }

    public static synchronized boolean iniciarSesion(
            String nombre, String contrasena)
            throws IOException, ClassNotFoundException {

        ArrayList<Usuario> usuarios = cargar();

        for (Usuario usuario : usuarios) {

            if (usuario.getNombreUsuario().equals(nombre)
                    && usuario.getContrasena().equals(contrasena)) {

                return true;
            }
        }

        return false;
    }
}