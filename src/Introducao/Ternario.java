package Introducao;

public class Ternario {
    public static void main(String[] args) {
        
        int nota =8;

        String resultado = nota>=7 ? "Aprovado" : "Reprovado";
        System.out.println(resultado);

        int nota2 = 6;

        String resultado2 = nota2 >=7 ? "Aprovado" : nota2 >= 5? "Recuperação" : "Reprovado";
        System.out.println(resultado2);
    }
}
