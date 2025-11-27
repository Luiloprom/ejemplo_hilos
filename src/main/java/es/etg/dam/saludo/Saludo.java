package es.etg.dam.saludo;

public abstract class Saludo extends Thread{
    protected String saludo;

    public Saludo(String a){
        saludo = a;
    }

    @Override
    public void run(){
        System.out.println(saludo);
    };
}
