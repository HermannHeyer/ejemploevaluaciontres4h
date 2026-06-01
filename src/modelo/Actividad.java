package modelo;

/*
 * CLASE PADRE: Actividad
 *
 * Esta clase representa una actividad escolar general.
 * Una actividad puede ser una tarea, un proyecto u otro tipo de trabajo.
 *
 * Aquí se guardan los datos comunes que tendrán todas las actividades:
 * - titulo
 * - asignatura
 * - notaBase
 */
public class Actividad {

    private String titulo;
    private String asignatura;
    private double notaBase;

    public Actividad(String titulo, String asignatura, double notaBase) {
        this.titulo = titulo;
        this.asignatura = asignatura;
        this.notaBase = notaBase;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public double getNotaBase() {
        return notaBase;
    }

    public String getTipo() {
        return "Actividad";
    }

    /*
     * Este método muestra los datos básicos.
     * Las clases hijas pueden sobrescribirlo con @Override
     * para mostrar información más específica.
     */
    public String mostrarDatos() {
        return "Título: " + titulo
                + " | Asignatura: " + asignatura
                + " | Nota base: " + notaBase;
    }
}
