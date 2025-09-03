package model;

public class ImprimeLetras implements Runnable{

    public void run(){
        for(char x = 'A'; x <= 'E'; x++ ){
            System.out.println("Letra: " + x);
            try{
                Thread.sleep(500);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
