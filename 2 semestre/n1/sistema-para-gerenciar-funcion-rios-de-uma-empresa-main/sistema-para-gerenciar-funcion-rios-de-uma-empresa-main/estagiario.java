public class estagiario extends funcionario{

    public estagiario(String nome ,Double salario){
        super(nome, salario);


    }

    @Override

    public void calcularSalario(){
        System.out.println("O estagiario : "+ nome + "\n" + "recebe :" + salario/2);

    }
    
}
