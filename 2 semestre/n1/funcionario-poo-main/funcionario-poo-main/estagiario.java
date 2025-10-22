public class estagiario extends funcionario {

    public estagiario (String nome,Double salario){
        super(nome, salario);
     }

     

     @Override

     public void mostarInfo(){
        System.out.println(nome);
        System.out.println(salario);
     }
    
}
