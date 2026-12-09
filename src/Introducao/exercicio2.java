package Introducao;

import java.util.Scanner;
public class exercicio2 {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Digite o valor de um lado do quadrado: ");
        var lado = scanner.nextInt();
        var area = lado*lado;

        System.out.printf("O quadrado tem %s de area", area);
    }
    
}
