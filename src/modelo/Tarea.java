package modelo;

/*
 * CLASE HIJA: Tarea
 *
 * extends Actividad:
 * Significa que Tarea hereda de Actividad.
 * Una Tarea es un tipo de Actividad.
 *
 * implements Calificable:
 * Significa que Tarea acepta cumplir el contrato de la interfaz Calificable.
 * Por eso debe tener el método calcularNotaFinal().
 */
public class Tarea extends Actividad implements Calificable {

    private int ejercicios;

    public Tarea(String titulo, String asignatura, double notaBase, int ejercicios) {
        super(titulo, asignatura, notaBase);
        this.ejercicios = ejercicios;
    }

    public int getEjercicios() {
        return ejercicios;
    }

    /*
     * @Override indica que estamos escribiendo un método que viene
     * de una interfaz o de una clase padre.
     *
     * En este caso, calcularNotaFinal() viene de la interfaz Calificable.
     *
     * Fórmula simple:
     * Si la tarea tiene 5 o más ejercicios, suma 0.3 puntos.
     * La nota máxima será 7.0.
     */
    @Override
    public double calcularNotaFinal() {
        double notaFinal = getNotaBase();

        if (ejercicios >= 5) {
            notaFinal = notaFinal + 0.3;
        }

        if (notaFinal > 7.0) {
            notaFinal = 7.0;
        }

        return notaFinal;
    }

    @Override
    public String getTipo() {
        return "Tarea";
    }

    @Override
    public String mostrarDatos() {
        return "Tarea | " + super.mostrarDatos()
                + " | Ejercicios: " + ejercicios;
    }
}
