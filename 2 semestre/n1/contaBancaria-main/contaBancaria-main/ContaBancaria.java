//01) Crie uma classe chamada ContaBancaria que tenha os seguintes:
//• atributos: String nome; double saldo
//• método: depositar; sacar; exibirSaldo


public class ContaBancaria{
    String nome;
    Double saldo;

    public void depositar(double deposito){
        saldo += deposito;
        System.out.println("Foi depositado: " +deposito);
    }
    public void sacar(double saque){
        saldo -= saque;
        if(saque > saldo){
            System.out.println("Saldo insuficiente");   
        }
        else{
            System.out.println("Valor sacado: " + saque);
        }
        
    }
    public void exibirSaldo(){
        System.out.println("Saldo atual: " + saldo);
    }
}

