package principal;


import model.Contador;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando as threads ");

        Contador corredor1 = new Contador("Alex",10, "Corredor 1");
        Contador corredor2 = new Contador("Bob", 20, "Corredor 2");
        Contador corredor3 = new Contador("Anna",30,"Corredor 3");

        Thread t1 = new Thread(corredor1);
        Thread t2 = new Thread(corredor2);
        Thread t3 = new Thread(corredor3);

        t1.start();
        t2.start();
        t3.start();
        try{
            t1.join();
            t2.join();
            t3.join();
        }
        catch(InterruptedException e){
            System.out.println("Erro:" + e);
        }

        System.out.println("Threads iniciadas ");


    }
}