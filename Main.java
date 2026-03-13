import java.util.ArrayList;
import java.util.Scanner;

import clases.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Biblioteca> materiales = new ArrayList<>();

        int opcion;

        do {

            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar revista");
            System.out.println("3. Prestar material");
            System.out.println("4. Devolver material");
            System.out.println("5. Mostrar materiales");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("Codigo:");
                    String codigo = sc.nextLine();

                    System.out.println("Titulo:");
                    String titulo = sc.nextLine();

                    System.out.println("Año:");
                    int anio = sc.nextInt();
                    sc.nextLine();

                    materiales.add(new Libro(codigo, titulo, anio));

                    break;

                case 2:

                    System.out.println("Codigo:");
                    codigo = sc.nextLine();

                    System.out.println("Titulo:");
                    titulo = sc.nextLine();

                    System.out.println("Año:");
                    anio = sc.nextInt();
                    sc.nextLine();

                    materiales.add(new Revista(codigo, titulo, anio));

                    break;

                case 3:
                    System.out.println("Ingrese el codigo del material a prestar:");
                    String codigoBuscar = sc.nextLine();

                    for (Biblioteca m : materiales) {

                        if (m.getCodigo().equals(codigoBuscar)) {
                            m.prestar();
                        }

                    }

                    break;

                case 4:
                    System.out.println("Ingrese el codigo del material a devolver:");
                    codigoBuscar = sc.nextLine();

                    for (Biblioteca m : materiales) {

                        if (m.getCodigo().equals(codigoBuscar)) {
                            m.devolver();
                        }

                    }

                    break;

                case 5:

                    for (Biblioteca m : materiales) {
                        m.mostrarInformacion();
                        System.out.println("-----");
                    }

                    break;
            }

        } while (opcion != 0);
    }
}
