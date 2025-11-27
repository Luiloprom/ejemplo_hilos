package es.etg.dam.sync;

public class Hilo extends Thread {
    private Contador contador;

    public Hilo(Contador c) {
        contador = c;
    }

    @Override
    public void run() {

        for (int i = 0; i < App.TOTAL; i++) {
            contador.sumar();
        }

    }
}

