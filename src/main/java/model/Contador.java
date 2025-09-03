package model;

public class Contador implements Runnable {
    private String name;

    public Contador() {}

    public Contador(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
            System.out.println(this.name + " : " + i);

            try{
                Thread.sleep(500);
            }
            catch(InterruptedException e){
                System.out.println("Error" + e);
                Thread.currentThread().interrupt();
            }

        }


    }
}
