package app;

import controlador.ActividadControlador;
import java.util.Scanner;

/*
 * CLASE PRINCIPAL
 *
 * Esta clase funciona como la vista por consola.
 * Aquí el usuario ve el menú y escribe los datos.
 */
public class Principal {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ActividadControlador controlador = new ActividadControlador();

        int opcion = 0;

        do {
            System.out.println("=================================");
            System.out.println(" SISTEMA DE ACTIVIDADES ESCOLARES ");
            System.out.println("=================================");
            System.out.println("1. Registrar tarea");
            System.out.println("2. Registrar proyecto");
            System.out.println("3. Listar actividades");
            System.out.println("4. Calcular nota final de la última actividad");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(entrada.nextLine());

                switch (opcion) {
                    case 1:
                        registrarTarea(entrada, controlador);
                        break;

                    case 2:
                        registrarProyecto(entrada, controlador);
                        break;

                    case 3:
                        System.out.println(controlador.listarActividades());
                        break;

                    case 4:
                        System.out.println(controlador.calcularNotaUltimaActividad());
                        break;

                    case 5:
                        System.out.println("Programa finalizado.");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número válido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();

        } while (opcion != 5);
    }

    private static void registrarTarea(Scanner entrada, ActividadControlador controlador) {
        System.out.println("--- Registrar tarea ---");

        System.out.print("Título: ");
        String titulo = entrada.nextLine();

        System.out.print("Asignatura: ");
        String asignatura = entrada.nextLine();

        System.out.print("Nota base entre 1.0 y 7.0: ");
        double notaBase = Double.parseDouble(entrada.nextLine());

        System.out.print("Cantidad de ejercicios: ");
        int ejercicios = Integer.parseInt(entrada.nextLine());

        controlador.agregarTarea(titulo, asignatura, notaBase, ejercicios);
        System.out.println("Tarea registrada correctamente.");
    }

    private static void registrarProyecto(Scanner entrada, ActividadControlador controlador) {
        System.out.println("--- Registrar proyecto ---");

        System.out.print("Título: ");
        String titulo = entrada.nextLine();

        System.out.print("Asignatura: ");
        String asignatura = entrada.nextLine();

        System.out.print("Nota base entre 1.0 y 7.0: ");
        double notaBase = Double.parseDouble(entrada.nextLine());

        System.out.print("Cantidad de integrantes: ");
        int integrantes = Integer.parseInt(entrada.nextLine());

        controlador.agregarProyecto(titulo, asignatura, notaBase, integrantes);
        System.out.println("Proyecto registrado correctamente.");
    }
}
