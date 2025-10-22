public class programador extends funcionario{
     Double horasExtras;
    public programador(String nome,Double salario){
        super(nome ,salario);

    }

 public void calcularSalario(Double horasExtras){
    System.out.println("O programador : "+ nome + "\n" + "recebe :" + (salario+(horasExtras*50)));

 }
    
}
