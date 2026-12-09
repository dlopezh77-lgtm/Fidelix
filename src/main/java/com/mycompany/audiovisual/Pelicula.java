

package com.mycompany.audiovisual;
public class Pelicula extends Audiovisual implements Comparable {
    
    
    public Pelicula(String titulo, int anio, String genero) {
    super(titulo, anio, genero);
    }
    
    @Override
    public int compareTo(Object o1) {
    Pelicula otraPelicula = (Pelicula) o1;
    return this.getTitulo().compareTo(otraPelicula.getTitulo());
}
    

}
