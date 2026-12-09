package Introducao;

public class CaixaEletronico {
    public static void main(String[] args) {

        double saldo = 25.0;
        double valorSolicitado = 26.0;

        System.out.println("Saldo: "+ saldo);
        System.out.println("Valor solicitado: "+valorSolicitado);
        if (valorSolicitado < saldo){
            saldo = saldo - valorSolicitado;
            System.out.println("Valor Retirado");
        }
        else{
            System.out.println("Valor inválido ou acima do saldo");
        }
        System.out.print("Valor na conta: "+saldo);
    }
}
