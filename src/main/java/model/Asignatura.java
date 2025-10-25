package model;

public class Asignatura {

    private String nombre;
    private int nota;

    //CONSTRUCTOR
    public Asignatura(String nombre, int nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    //GETTER
    public String getNombre() {
        return nombre;
    }

    public int getNota() {
        return nota;
    }


    @Override
    public String toString() {
        return "Asignatura: "+ nombre + "\nnota: "+ nota;
    }
}
