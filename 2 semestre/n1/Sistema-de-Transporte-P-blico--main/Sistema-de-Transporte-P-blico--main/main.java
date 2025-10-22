public class main{
    public static void main(String[]args){
        onibus onibus = new onibus(15.50);

        onibus.calcularTarifa(5);

        System.out.println("===================================");

        trem trem = new trem (20.0);

        trem.calcularTarifa(5);
    }
}