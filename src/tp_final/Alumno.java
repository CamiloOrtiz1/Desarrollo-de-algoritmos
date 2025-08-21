package tp_final;

public class Alumno {

    //Atributos
    private String apellido;
    private String nombre;
    private int legajo;
    private int grado;
    private float promedioGeneral;

    //Constructores
    //En este caso el constructor está dado para un Alumno con todos sus datos
    public Alumno(String elApellido, String elNombre, int elLegajo, int elGrado, float elPromedioGeneral) {
        apellido = elApellido;
        nombre = elNombre;
        legajo = elLegajo;
        grado = elGrado;
        promedioGeneral = elPromedioGeneral;
    }

    //Este constructor guarda a un alumno solamente con su legajo
    public Alumno(int elLegajo) {
        legajo = elLegajo;
    }

    //Observadores
    public String getApellido() {
        return apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public int getLegajo() {
        return legajo;
    }

    public int getGrado() {
        return grado;
    }

    public float getPromedio() {
        return promedioGeneral;
    }

    public String toString() {
        return apellido + "; " + nombre + "; " + legajo + "; " + grado + "; " + promedioGeneral;
    }

    public boolean equals(Alumno otroAlumno) {
        return legajo == otroAlumno.getLegajo();
    }

    //Modificadores
    public void setGrado(int elGrado) {
        grado = elGrado;
    }

    public void setPromedio(float elPromedio) {
        promedioGeneral = elPromedio;
    }
}
