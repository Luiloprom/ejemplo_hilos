package es.etg.dam.sync;

public class App {
    public final static int TOTAL = 1000;

    public static void main(String[] args) throws Exception{

        Contador contador = new Contador();

        for (int i = 0; i < TOTAL; i++) {
            Hilo h = new Hilo(contador);
            h.start();
        }
        Thread.sleep(TOTAL*5);
        System.out.println(contador.getTotal());

    }

}
