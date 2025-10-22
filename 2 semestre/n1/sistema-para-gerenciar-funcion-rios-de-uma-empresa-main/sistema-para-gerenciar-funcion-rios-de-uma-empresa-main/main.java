public class main{
    public static void main(String[]args){
        
        gerente gerente = new gerente("marcos",15000.0);

        gerente.calcularSalario(500.0);

        System.out.println("======================================");

        programador programador = new programador("flavio", 5000.0);

        programador.calcularSalario(20.0);

        System.out.println("======================================");

        estagiario estagiario = new estagiario("kleber", 1200.0);

        estagiario.calcularSalario();



        

    }
}