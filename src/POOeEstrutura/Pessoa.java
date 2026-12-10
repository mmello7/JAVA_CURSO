package POOeEstrutura;

public class Pessoa {

    private String nome;

    private int idade;

    public void setName (String nome){
        this.nome = nome;
    }

    public void setAge(int idade){
        this.idade = idade;
    }
    public String getName(){
        return nome;
    }

    public int getAge(){
        return idade;
    }

}
