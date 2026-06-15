package ex02;

import java.util.Scanner;

// Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o lado do quadrado: ");
        double lado = sc.nextDouble();

        Square square = new Square(lado);

        System.out.println("A área do quadrado é equivalente à: " + square.calcularArea());
    }
}
