package clases;

public class Libro extends Biblioteca{

    public Libro(String codigo, String titulo, int anioPublicacion) {
        super(codigo, titulo, anioPublicacion);
    }

    public void prestar() {
        if (!prestado) {
            prestado = true;
            System.out.println("Libro prestado");
        } else {
            System.out.println("El libro ya está prestado");
        }
    }

    public void devolver() {
        prestado = false;
        System.out.println("Libro devuelto");
    }

    public void reservar() {
        System.out.println("Libro reservado");
    }

    public void mostrarInformacion() {
        System.out.println("Código: " + codigo);
        System.out.println("Título: " + titulo);
        System.out.println("Año: " + anioPublicacion);
        System.out.println("Prestado: " + prestado);
    }
}
