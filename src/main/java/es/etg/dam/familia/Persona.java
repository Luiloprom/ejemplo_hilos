package es.etg.dam.familia;

import java.util.Random;

public abstract class Persona extends Thread{
    protected String nombre;

    public Persona(String nombre){
        this.nombre = nombre;
    }

    @Override
    public void run() {
        Random random = new Random();
        int delay = 3000 + random.nextInt(7000);
        try {
            Thread.sleep(delay);
            System.out.println(toString());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String toString() {
        return nombre + " se a levantado";
    }

    
}
