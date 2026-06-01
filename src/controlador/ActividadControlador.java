package controlador;

import java.util.ArrayList;
import modelo.Actividad;
import modelo.Calificable;
import modelo.Proyecto;
import modelo.Tarea;

/*
 * CONTROLADOR
 *
 * Esta clase administra la lógica del programa.
 * Aquí se guarda el ArrayList y se crean los objetos.
 */
public class ActividadControlador {

    /*
     * POLIMORFISMO:
     * El ArrayList es de tipo Actividad, pero puede guardar objetos Tarea
     * y Proyecto, porque ambas clases heredan de Actividad.
     */
    private ArrayList<Actividad> actividades;

    public ActividadControlador() {
        actividades = new ArrayList<>();
    }

    public void agregarTarea(String titulo, String asignatura, double notaBase, int ejercicios) {
        validarDatos(titulo, asignatura, notaBase);

        if (ejercicios <= 0) {
            throw new IllegalArgumentException("La cantidad de ejercicios debe ser mayor que cero.");
        }

        Actividad actividad = new Tarea(titulo, asignatura, notaBase, ejercicios);
        actividades.add(actividad);
    }

    public void agregarProyecto(String titulo, String asignatura, double notaBase, int integrantes) {
        validarDatos(titulo, asignatura, notaBase);

        if (integrantes <= 0) {
            throw new IllegalArgumentException("La cantidad de integrantes debe ser mayor que cero.");
        }

        Actividad actividad = new Proyecto(titulo, asignatura, notaBase, integrantes);
        actividades.add(actividad);
    }

    public String listarActividades() {
        if (actividades.isEmpty()) {
            return "No hay actividades registradas.";
        }

        String texto = "";

        for (int i = 0; i < actividades.size(); i++) {
            Actividad a = actividades.get(i);
            texto += (i + 1) + ". " + a.mostrarDatos() + "\n";
            texto += "Tipo: " + a.getTipo() + "\n";
            texto += "-----------------------------\n";
        }

        return texto;
    }

    public String calcularNotaUltimaActividad() {
        if (actividades.isEmpty()) {
            return "No hay actividades registradas.";
        }

        Actividad ultima = actividades.get(actividades.size() - 1);

        if (ultima instanceof Calificable) {
            Calificable c = (Calificable) ultima;
            double notaFinal = c.calcularNotaFinal();

            return "Última actividad: " + ultima.getTitulo()
                    + "\nTipo: " + ultima.getTipo()
                    + "\nNota base: " + ultima.getNotaBase()
                    + "\nNota final: " + notaFinal;
        }

        return "La actividad no es calificable.";
    }

    private void validarDatos(String titulo, String asignatura, double notaBase) {
        if (titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }

        if (asignatura.trim().isEmpty()) {
            throw new IllegalArgumentException("La asignatura no puede estar vacía.");
        }

        if (notaBase < 1.0 || notaBase > 7.0) {
            throw new IllegalArgumentException("La nota base debe estar entre 1.0 y 7.0.");
        }
    }
}
