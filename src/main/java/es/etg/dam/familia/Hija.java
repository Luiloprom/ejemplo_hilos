package es.etg.dam.familia;

public class Hija extends Persona{

    public Hija(String nombre) {
        super(nombre);
    }

    @Override
    public String toString() {
        return super.toString()+" y es hija";
    }
    
}
