package Introducao;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Olá, informe o seu nome: ");
        String nome = scanner.next();
        System.out.print("Informe sua idade: ");
        int idade = scanner.nextInt();
        System.out.printf("Olá %s, você tem %s anos. \n", nome, idade);
        System.out.println("Bem-vindo(a)!");
    }
}

