package POOeEstrutura;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var homem = new Pessoa();
        homem.setName("João");
        homem.setAge(23);

        var mulher = new Pessoa();
        mulher.setName("Maria");
        mulher.setAge(22);

        System.out.println("Mulher nome: "+ mulher.getName() + " idade: " + mulher.getAge());
        System.out.println("Homem nome: "+ homem.getName()+ " idade: " + homem.getAge());
        }
}
