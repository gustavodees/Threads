package model;

public class Contador implements Runnable {
    private String name;
    private String corredor;
    private int distanciaInicial;

    public Contador() {}

    public Contador(String name, int distanciaInicial, String corredor) {
        this.name = name;
        this.distanciaInicial = distanciaInicial;
        this.corredor = corredor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDistanciaInicial() {
        return distanciaInicial;
    }

    public void setDistanciaInicial(int distanciaInicial) {
        this.distanciaInicial = distanciaInicial;
    }

    public String getCorredor() {
        return corredor;
    }

    public void setCorredor(String corredor) {
        this.corredor = corredor;
    }



    @Override
    public void run() {
            for (int i = 10; i<=  100; i+= 10 + distanciaInicial) {
                System.out.println(this.name + " Avançou para " + i + " metros");

                try {
                    Thread.sleep(400);

                } catch (InterruptedException e) {
                    System.out.println("Error" + e);
                    Thread.currentThread().interrupt();
                }


            }
            System.out.println(this.name + " cruzou a linha de chegada! ");

    }
}
