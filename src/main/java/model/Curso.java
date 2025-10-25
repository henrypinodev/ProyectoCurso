package model;

public class Curso {

    private String nombre;
    private Alumno[] alumnos = new Alumno[3];
    private Asignatura[] asignaturas = new Asignatura[4];
    private int contador;


    // CONSTRUCTOR
    public Curso(String nombre) {
        this.nombre = nombre;
    }

    //GETTER

    public String getNombre() {
        return nombre;
    }

    public Alumno[] getAlumnos() {
        return alumnos;
    }

    public Asignatura[] getAsignaturas() {
        return asignaturas;
    }


    // METODOS


    public void agregarAlumno (Alumno pp){
        boolean agregado = false;
       f:
        for (int i = 0; i < alumnos.length; i++) {
           if (alumnos[i] == null) {
               this.alumnos[i] = pp;
               agregado = true;
               break f;
           }
        }
        if (!agregado){
            System.out.println("No hay espacio para curso");
        }
    }

    public void agregarAsignatura(Asignatura asig){
        boolean agregado = false;
        for(int i = 0; i < asignaturas.length; i++) {
            if (asignaturas[i] == null){
                asignaturas[i] = asig;
                agregado = true;
                break;
            }

        }
        if (!agregado){
            System.out.println("No hay espacio para asignaturas");
        }
    }

    @Override
    public String toString() {
        return "nombre del curso: "+ nombre;
    }

    public double promedios() {
        double suma = 0;
        for (Asignatura asig: asignaturas){
            if (asig != null){
                suma = suma + asig.getNota();
                contador++;
            }
        }
        return contador > 0 ? (suma / contador) : 0;
    }


}
