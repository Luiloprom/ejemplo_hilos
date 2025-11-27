package es.etg.dam.familia;

public class Hijo extends Persona{

    public Hijo(String nombre) {
        super(nombre);
    }

    @Override
    public String toString() {
        return super.toString()+ " y es hijo";
    }

    
    
}
