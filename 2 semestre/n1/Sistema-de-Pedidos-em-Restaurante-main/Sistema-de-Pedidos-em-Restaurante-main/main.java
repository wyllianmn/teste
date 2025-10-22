public class main{
    public static void main(String[]args){

        pedidoMesa pedidomesa = new pedidoMesa(150.0);

        pedidomesa.calcularValorFinal();


        System.out.println("==============================================");

        pedidoDelivery pedidodelivery = new pedidoDelivery(95.0);

        pedidodelivery.calcularValorFinal();

    }

}