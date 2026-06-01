package modelo;

/*
 * CLASE HIJA: Proyecto
 *
 * Proyecto también hereda de Actividad e implementa Calificable.
 * Esto permite que se guarde junto con Tarea dentro de un ArrayList<Actividad>.
 */
public class Proyecto extends Actividad implements Calificable {

    private int integrantes;

    public Proyecto(String titulo, String asignatura, double notaBase, int integrantes) {
        super(titulo, asignatura, notaBase);
        this.integrantes = integrantes;
    }

    public int getIntegrantes() {
        return integrantes;
    }

    /*
     * Este cálculo es diferente al de Tarea.
     * Eso demuestra polimorfismo: el mismo método calcularNotaFinal()
     * puede comportarse distinto según el tipo real del objeto.
     *
     * Fórmula simple:
     * Si el proyecto tiene entre 2 y 4 integrantes, suma 0.5 puntos.
     * La nota máxima será 7.0.
     */
    @Override
    public double calcularNotaFinal() {
        double notaFinal = getNotaBase();

        if (integrantes >= 2 && integrantes <= 4) {
            notaFinal = notaFinal + 0.5;
        }

        if (notaFinal > 7.0) {
            notaFinal = 7.0;
        }

        return notaFinal;
    }

    @Override
    public String getTipo() {
        return "Proyecto";
    }

    @Override
    public String mostrarDatos() {
        return "Proyecto | " + super.mostrarDatos()
                + " | Integrantes: " + integrantes;
    }
}
