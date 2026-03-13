package clases;

import interfaces.MaterialBiblioteca;

public abstract class Biblioteca implements MaterialBiblioteca{

    protected String codigo ;
    protected String titulo;
    protected boolean prestado;
    protected int anioPublicacion;

    public Biblioteca(String codigo, String titulo,  int anioPublicacion) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.prestado = false;
        this.anioPublicacion = anioPublicacion;
    
    }

    public String getCodigo() {
        return codigo;
    }

    





}
