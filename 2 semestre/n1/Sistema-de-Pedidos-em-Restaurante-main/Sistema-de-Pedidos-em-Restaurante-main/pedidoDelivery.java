public class pedidoDelivery extends pedido {

    public pedidoDelivery(Double valor){
        super(valor);
    }

    public void calcularValorFinal(){
        System.out.println("valor do pedido do delivery: " + (valor+(valor*0.05)));
        
    }
    
}
