package Introducao;

public class bitwise {

    public static void main(String[] args) {

        var val1 = 6;
        var binary1 = Integer.toBinaryString(val1);
        System.out.printf("Primeiro numero da operacao %s (representacao binaria %s) \n", val1, binary1);

        var val2 = 5;
        var binary2 = Integer.toBinaryString(val2);
        System.out.printf("Primeiro numero da operacao %s (representacao binaria %s) \n", val2, binary2);
    
        var result = val1 << val2;
        var binary3 = Integer.toBinaryString(result);
        

        System.out.printf("%s << %s = %s (representacao binaria %s)\n", val1, val2, result, binary3);
        
        /*var result = ~val1;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf(" ~%s = %s (representacao binaria %s)\n", val1, result, binaryResult);
        */
        

    
    }
    
}
