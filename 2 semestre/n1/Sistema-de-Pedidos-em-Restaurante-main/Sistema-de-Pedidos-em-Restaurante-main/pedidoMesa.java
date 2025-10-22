public class pedidoMesa extends pedido {

    public pedidoMesa(Double valor){
        super(valor);
    }

    public void calcularValorFinal(){
        System.out.println("valor do pedido da mesa: " + (valor+(valor*0.1)));
        
    }


    
}
