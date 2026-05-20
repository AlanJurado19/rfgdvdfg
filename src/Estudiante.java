public class Estudiante extends Persona {
    private int semestre;
    private String carrera;

    public Estudiante(String nombre, String apellido, int edad,
                       int semestre, String carrera){
        super(nombre, apellido, edad);   //llama al constructor de persona
        this.semestre = semestre;
        this.carrera = carrera;

    }
    public String getCarrera() { return carrera; }
    public int getSemestre() { return semestre; }


    @Override
    public String toString() {
        return super.toString() + ", Carrera: " + carrera + ", Semestre: " + semestre;

    }
}

