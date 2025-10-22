public class gerente extends funcionario {

     public gerente (String nome, Double salario){
        super(nome,salario);
     }

     

     @Override

     public void mostarInfo(){
        System.out.println(nome);
        System.out.println(salario);
     }

    
}
