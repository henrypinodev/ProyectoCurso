package model;

public class Alumno {

    private String nombre;
    private String apellido;
    private int edad;

    //CONSTRUCTORES
    public Alumno(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    //GETTER


    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Alumno:  \nNombre: "+ nombre +  "\nApellido: "+ apellido + "\nEdad: "+ edad;
    }
}
