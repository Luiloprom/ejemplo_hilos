package es.etg.dam.alumnos;

public class Alumno extends Thread{
    private final int MAX_NUMERO = 10;

    private final String nombre;

    public Alumno(String nombre){
        this.nombre = nombre;
    }

    @Override
    public void run(){
        contar();
    }

    public void contar(){
        for (int i = 1; i <= MAX_NUMERO; i++) {
            System.out.println(nombre + " " + i);
        }
    }

}
