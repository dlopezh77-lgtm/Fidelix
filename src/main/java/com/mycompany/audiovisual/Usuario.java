package com.mycompany.audiovisual;

import javax.swing.JOptionPane;
import java.io.Serializable;

public class Usuario implements Comparable<Usuario>, Serializable {
    
    private String nombreUsuario;
    private String email;
    private String contrasena;
    
    public Usuario(String nombreUsuario, String email, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.email = email;
        this.contrasena = contrasena;
    }
    
  @Override
   public int compareTo(Usuario otroUsuario) {
   return this.getNombreUsuario().compareTo(otroUsuario.getNombreUsuario());
    }
    
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    
    public static void IniciarSesion(Usuario usuario) {
        JOptionPane.showMessageDialog(
            null,
            "¡Bienvenido! " + usuario.getNombreUsuario()
        );
    }
}