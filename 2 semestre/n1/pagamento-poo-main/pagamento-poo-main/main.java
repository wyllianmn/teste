public class main {
    public static void main(String[]args){

        pagar[] pago = new pagar[3];

        pago[0] = new pagamentoPix();
        pago[1] = new pagamentoDebito();
        pago[2]= new pagamentoCredito();

        for(int i = 0;i < pago.length;i++){
            pago[i].realizarPagamento();
        }

    }
    
}
