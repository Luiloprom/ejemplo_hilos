package es.etg.dam.join;

public class App {
    public static void main(String[] args) throws InterruptedException{

        Tarea t1 = new Tarea("t1",3000);
        Tarea t2 = new Tarea("t2",2000);
        Tarea t3 = new Tarea("t3",1000);
        Tarea t4 = new Tarea("t4",4000);
    
        // Se van a lanzar t1 y t2 en paralelo
        System.out.println("Ejecuto t1 y t2");
        t1.start();
        t2.start();   

        // Voy a esperar a que acabe t1
        System.out.println("Espero a que acabe t1 para ejecutar t3 y t4");
        t1.join();

        System.out.println("Ejecuto t3");
        t3.start();  

        //Espero a que acabe t2
        System.out.println("Espero a que acabe t2 para ejecutar t4");
        t2.join();

        System.out.println("Ejecuto t4");
        t4.start();  
    }
}
