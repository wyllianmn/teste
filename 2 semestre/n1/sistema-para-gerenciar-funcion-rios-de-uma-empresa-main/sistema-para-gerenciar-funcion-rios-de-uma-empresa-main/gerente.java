public class gerente extends funcionario {
    Double bonus;

    public gerente(String nome,Double salario){
        super(nome,salario);

    }


    public void calcularSalario(Double bonus){
    
        System.out.println("O gerente : "+ nome + "\n" + "recebe :" + (salario + bonus));
    }



}