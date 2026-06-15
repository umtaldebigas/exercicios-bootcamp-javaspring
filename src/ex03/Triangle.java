package ex03;

public class Triangle {
    private double base;
    private double altura;

    public Triangle(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double calcularArea(){
        return base * altura;
    }
}
