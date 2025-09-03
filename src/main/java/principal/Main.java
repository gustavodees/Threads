package principal;


import model.Contador;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando as threads ");
        Contador tarefa1 = new Contador("Olá do Runnable 1");
        Contador tarefa2 = new Contador("Olá do Runnable 1");

        Thread t1 = new Thread(tarefa1);
        Thread t2 = new Thread(tarefa2);

        t1.start();
        t2.start();

        System.out.println("Threads iniciadas ");


    }
}