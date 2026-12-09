package Introducao;

import java.util.Scanner;

public class exercicio3 {

    public static void main(String[] args) {
        
        var scanner = new Scanner(System.in);
        System.out.println("Area de um retangulo!");
        System.out.println("Digite o valor da base:");
        var base = scanner.nextInt();
        System.out.println("Digite o valor da altura: ");
        var altura = scanner.nextInt();

        var area =  base*altura;

        System.out.printf("A area do retangulo eh %s", area);
    }
}
