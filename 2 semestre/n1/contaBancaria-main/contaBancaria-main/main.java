public class main {
    public static void main(String[] args){
        ContaBancaria c1 = new ContaBancaria();

        c1.nome = "marcelo";
        c1.saldo = 2000.0;

        System.out.println("Nome do cliente: " + c1.nome);
        System.out.println("Saldo inicial: " + c1.saldo);
        System.out.println("-------------------------");
        

        
        c1.depositar(10);
        c1.sacar(5);
        c1.exibirSaldo();
        
    }
    
}
