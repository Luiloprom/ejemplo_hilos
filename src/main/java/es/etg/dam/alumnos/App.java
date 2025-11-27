package es.etg.dam.alumnos;

public class App {

    public static final String[] NOMBRES = {"Luis", "Dani", "David"};
    public static void main(String[] args) throws Exception {
        
        for (String nombre : NOMBRES) {
            Alumno a = new Alumno(nombre);
            a.start();
            a.join();
        }
    }

    

}
