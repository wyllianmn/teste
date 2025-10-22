//Crie uma classe chamada Pessoa que tenha os seguintes:
//• atributos: String nome; int idade; double altura; String nacionalidade
//• método: aniversário (para aumentar a idade da pessoa); exibir
//informações (nome, idade, altura e nacionalidade)



public class pessoa{
    String nome;
    int idade;
    float altura;
    String nacionalidade;

    public void anv(){
        idade++;
        System.out.format("Parabéns %s esta fazendo %d anos.\n", nome, idade);
    }
    public void info(){
        System.out.format("Nome: %s\nIdade: %d\nAltura: %.2f\nNacionalidade: %s\n", nome, idade, altura, nacionalidade);
    }

    
}