package clases;

public class Revista extends Biblioteca {

    public Revista(String codigo, String titulo, int anioPublicacion) {
        super(codigo, titulo, anioPublicacion);
    }

    public void prestar() {
        if (!prestado) {
            prestado = true;
            System.out.println("Revista prestada");
        } else {
            System.out.println("La revista ya está prestada");
        }
    }

    public void devolver() {
        prestado = false;
        System.out.println("Revista devuelta");
    }

    public void reservar() {
        System.out.println("Revista reservada");
    }

    public void mostrarInformacion() {
        System.out.println("Código: " + codigo);
        System.out.println("Título: " + titulo);
        System.out.println("Año: " + anioPublicacion);
        System.out.println("Prestado: " + prestado);
    }
}
   