

package com.mycompany.audiovisual;
public class Serie extends Audiovisual implements Comparable {
    
    public Serie(String titulo, int anio, String genero) {
    super(titulo, anio, genero);
    }
    
    
    @Override
    public int compareTo(Object o1) {
    Serie otraSerie = (Serie) o1;
    return this.getTitulo().compareTo(otraSerie.getTitulo());
}
    

    
}
