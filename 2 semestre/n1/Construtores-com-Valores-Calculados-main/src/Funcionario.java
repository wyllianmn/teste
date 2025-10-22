public class Funcionario {
    String nome;
    Double salarioBruto;
    Double salarioLiquido;

    public Funcionario(String nome,Double salarioBruto){
        this.nome = nome;
        this.salarioBruto = salarioBruto;

        this.salarioLiquido = salarioBruto - (salarioBruto*0.10);


    }

    public Funcionario(String nome){

        this.nome = nome;
        this.salarioBruto = 2000.0 ;
        this.salarioLiquido = salarioBruto - (salarioBruto*0.10);


    }

    public void  mostra(){
        System.out.println("nome: " + nome+ "\n"+ "salario liquido: " + salarioLiquido+"\n" +"salario bruto: "+ salarioBruto);

    }

}
