public class engenheiro extends funcionario {

     public engenheiro (String nome, Double salario){
        super(nome, salario);
     }

     

     @Override

     public void mostarInfo(){
        System.out.println(nome);
        System.out.println(salario);
     }
    
}
