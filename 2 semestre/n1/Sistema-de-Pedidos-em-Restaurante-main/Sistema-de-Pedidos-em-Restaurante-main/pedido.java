public class pedido {
    Double valor;

    public pedido(Double valor){
        this.valor = valor;

    } 

    public void calcularValorFinal(){
        System.out.println("valor do pedido: " + valor);
        
    }
}
