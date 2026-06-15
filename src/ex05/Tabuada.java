package ex05;

public class Tabuada {
    private int num;


    Tabuada(int num) {
        this.num = num;
    }

    public void calcularTabuada(){
        System.out.println("Calculando tabuada do " + this.num + "...");
        for (int i = 1; i < 11; i++){
            System.out.println(this.num + " x " + i + "=" + (this.num * i));
        }
    }
}
