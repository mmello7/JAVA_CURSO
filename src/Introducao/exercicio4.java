package Introducao;

import java.util.Scanner;

public class exercicio4 {

    public static void main(String[] args) {
        
        var scanner = new Scanner(System.in);

        System.out.print("Escreva o primeiro nome: ");
        var nome1 = scanner.next();
        System.out.printf("Digite a idade de %s: ", nome1);
        var idade1 = scanner.nextInt();

        System.out.print("Escreva o primeiro nome: ");
        var nome2 = scanner.next();
        System.out.printf("Digite a idade de %s: ",nome2);
        var idade2 = scanner.nextInt();

        var comparacao = idade1-idade2;

        if(idade1>idade2)
            System.out.printf("%s eh %s mais velho(a) que %s", nome1, comparacao, nome2);
        else
            System.out.printf("%s eh %s mais novo(a) que %s", nome1, comparacao, nome2);
    }
}
