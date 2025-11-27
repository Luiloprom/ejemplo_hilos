package es.etg.dam.familia;

public class App {
    public static void main(String[] args) {
        Persona madre1 = new Madre("Laura");
        Persona madre2 = new Madre("Claudia");
        Persona hijo = new Hijo("Luis");
        Persona hija = new Hija("Patricia");

        madre1.start();
        madre2.start();
        hijo.start();
        hija.start();

    }
}
