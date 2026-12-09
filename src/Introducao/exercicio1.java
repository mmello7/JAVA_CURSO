package Introducao;

import java.util.Scanner;

public class exercicio1 {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Escreva seu nome: ");
        String nome = scanner.next();
        System.out.println("Indique seu ano de nascimento: ");
        var ano = scanner.nextInt();

        int idade = 2026 - ano;

        System.out.println("Ola " +nome+"! Voce tem "+idade+" anos!");
    }
}
