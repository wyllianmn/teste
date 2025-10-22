public class Pessoa {
    String nome;
    int idade;
    public  Pessoa(String nome,int idade){
        this.nome = nome;
        this.idade = idade;

    }

    public  void  mostrar(){
        System.out.println("nome: "+nome);
        System.out.println("idade: "+idade);

    }
}
