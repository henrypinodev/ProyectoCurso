import model.Alumno;
import model.Asignatura;
import model.Curso;

public class EjemploCurso {
    /*
    ESTRUCTURA:
   1. Crea un curso.
   2. Agrega tres alumnos diferentes.
   3. Agrega cuatro asignaturas con distintas notas.
   4. Muestra por consola:
   5. El nombre del curso.
   6. Todos los alumnos (nombre completo y edad).
   7. Todas las asignaturas (nombre y nota).
   8. El promedio general de las notas.

     */

    public static void main(String[] args) {


        Curso cursoEdSuperior = new Curso("Kinesiologia");
        cursoEdSuperior.agregarAlumno(new Alumno("Marcelo", "Hidalgo", 21));
        cursoEdSuperior.agregarAlumno(new Alumno("Josefina", "perez", 22));
        cursoEdSuperior.agregarAlumno(new Alumno("Tamara", "Acosta", 22));
        cursoEdSuperior.agregarAlumno(new Alumno("mercedes", "Subecasaux", 22));

        cursoEdSuperior.agregarAsignatura(new Asignatura("Morfologia", 5));
        cursoEdSuperior.agregarAsignatura(new Asignatura("Huesos",6));
        cursoEdSuperior.agregarAsignatura(new Asignatura("histologia", 5));
        cursoEdSuperior.agregarAsignatura(new Asignatura("Fisiologia", 4));




        System.out.println(cursoEdSuperior.toString());


        for (Alumno alumnos : cursoEdSuperior.getAlumnos()) {
            if (alumnos != null){
                System.out.println("Nombre de los alumnos");
                System.out.println(alumnos);
            }
        }
        for (Asignatura asignaturas : cursoEdSuperior.getAsignaturas()){
            if (asignaturas != null){
                System.out.println("Nombre de asignaturas");
                System.out.println(asignaturas);
            }
        }

        System.out.println("Promedios: "+ cursoEdSuperior.promedios());











    }
}
