package ex05;

// Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número para ser multiplicado: ");
        int n = sc.nextInt();
        sc.nextLine();

        Tabuada tab = new Tabuada(n);

        tab.calcularTabuada();


    }
}
