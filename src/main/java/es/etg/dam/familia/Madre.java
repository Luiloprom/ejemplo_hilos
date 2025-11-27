package es.etg.dam.familia;

public class Madre extends Persona {

    public Madre(String nombre){
        super(nombre);
    }

    @Override
    public String toString() {
        return super.toString()+" y es madre";
    }
    
    
}
