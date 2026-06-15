package ex04;

// Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome da primeira pessoa: ");
        String nomePessoa1 = sc.nextLine();

        System.out.print("Digite a idade da primeira pessoa: ");
        int idadePessoa1 = sc.nextInt();
        sc.nextLine();

        Pessoa pessoa1 = new Pessoa(nomePessoa1, idadePessoa1);

        System.out.println("Digite o nome da segunda pessoa: ");
        String nomePessoa2 = sc.nextLine();

        System.out.print("Digite a idade da segunda pessoa: ");
        int idadePessoa2 = sc.nextInt();
        sc.nextLine();

        Pessoa pessoa2 = new Pessoa(nomePessoa2, idadePessoa2);
        int diferença = (pessoa1.getIdade() - pessoa2.getIdade());

        System.out.println("A diferença de idade entre " + pessoa1.getNome() + " e " + pessoa2.getNome() + " é: " + diferença);





    }
}
