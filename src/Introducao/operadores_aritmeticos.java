package Introducao;

import java.util.Scanner;

public class operadores_aritmeticos {
    public static void main(String[] args) {
        var scanner = new Scanner (System.in);
        System.out.println("Informe o primeiro número: ");
        var num1 = scanner.nextInt();  
        System.out.println("Informe o segundo número: ");
        var num2 = scanner.nextInt();
        
        if(num1>num2)
            System.out.println("O número" + num1+ " é maior!");
        else
            System.out.println("O número " +num2+ " é maior!");

        System.out.printf("A soma do número %s mais o número %s é: %s \n", num1, num2, num1+num2 );

        System.out.print("Descubra a raiz quadrada de: ");
        var num3 = scanner.nextInt();
        System.out.print(Math.sqrt(num3));
    }
}
