public class chamadaAluno {
    public String nome;
    private int idade;
    protected String matricula;

    public void exibirDados(String nome,String matricula){
        System.out.println("aluno: "+nome+"\nmatricula: "+matricula);

    }

    private void validarIdade(){

        if(idade <= 0){
            System.out.println("idade incorreta");
        }
        else {
            System.out.println("idade :"+idade);
        }

    }


    // metodo get do (private void validarIdade()) para conseguir escrever na classe main
    public void getValidarIdade(){

        if(idade <= 0){
            System.out.println("idade incorreta");
        }
        else {
            System.out.println("idade: "+getIdade());
        }

    }

    //get para retornar private int idade
    public int getIdade() {
        return idade;
    }
    //set para  modificar o private int idade
    public void setIdade(int idade) {
        this.idade = idade;
    }


}
