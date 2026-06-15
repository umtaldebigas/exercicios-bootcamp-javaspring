package ex03;

import java.util.Scanner;

// Escreva um código que receba a base e a altura de um retângulo, calcule sua área e exiba na tela

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a base do triangulo: ");
        double base = sc.nextDouble();

        System.out.println("Digite a altura do triangulo: ");
        double altura = sc.nextDouble();

        Triangle tri = new Triangle(base, altura);

        System.out.println("A área do triangulo é equivalente à: " + tri.calcularArea());
    }
}
