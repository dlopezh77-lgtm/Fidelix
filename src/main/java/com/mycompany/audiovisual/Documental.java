

package com.mycompany.audiovisual;
public class Documental extends Audiovisual implements Comparable {
    
    
    
    public Documental(String titulo, int anio, String genero) {
    super(titulo, anio, genero);
    }
    
    
    @Override
    public int compareTo(Object o1) {
    Documental otroDocumental = (Documental) o1;
    return this.getTitulo().compareTo(otroDocumental.getTitulo());
}
    
    

}
