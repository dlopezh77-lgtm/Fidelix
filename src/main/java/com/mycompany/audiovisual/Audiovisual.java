/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.audiovisual;
import java.util.ArrayList;

public abstract class Audiovisual {
    
    private String titulo;
    private int anio;
    private String genero;
    private static ArrayList<String> listaComentarios = new ArrayList<>();
    
    
    public static void agregarComentario(String comentario){
    
    listaComentarios.add(comentario);
            
            }
    
    
    public Audiovisual(String titulo, int anio, String genero) {
        this.titulo = titulo;
        this.anio = anio;
        this.genero = genero;
    }
    
        

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    
    
    
    
}
