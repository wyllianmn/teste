public class Aluno {
    public String nome;
    private int idade;
    protected String matricula;

    public void exibirDados(){
        System.out.println("nome: "+ nome+"\nmatricula: "+matricula );
        validarIdade();
    }

    private void validarIdade(){
        if(idade>0){
            System.out.println("idade valida");
        }
        else {
            System.out.println("idade invalida");
        }
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }




}
