package es.etg.dam.saludo;

public class App {
    public static void main(String[] args) {
        Saludo ciao = new Ciao();
        Saludo hello = new Hello();
        Saludo hola = new Hola();

        ciao.start();
        hello.start();
        hola.start();
    }
}