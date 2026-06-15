package ex02;

public class Square {
    private double lado;

    public  Square(double lado) {
        this.lado = lado;
    }

    public double calcularArea(){
        return lado*lado;
    }
}
