package ex01;

// Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Olá 'Fulano' você tem 'X' anos"

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String name = sc.nextLine();

        System.out.println("Digite sua idade: ");
        int age = sc.nextInt();

        Person person = new Person(name, age);

        System.out.println("Olá " + person.getName() + ", você tem " + person.getAge() + " anos.");
    }
}