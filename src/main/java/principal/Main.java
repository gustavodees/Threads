package principal;


import model.ImprimeLetras;
import model.ImprimeNumeros;

public class Main {
    public static void main(String[] args) {
        ImprimeNumeros  imprimeNumeros = new ImprimeNumeros();
        ImprimeLetras  imprimeLetras = new ImprimeLetras();

        Thread t1 = new Thread(imprimeNumeros);
        Thread t2 = new Thread(imprimeLetras);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Error"+e);
        }


    }
}