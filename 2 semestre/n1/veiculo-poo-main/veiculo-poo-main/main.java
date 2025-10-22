public class main{
    public static void main(String[]args){
        caminhao caminhao = new caminhao("volvo", "FH540", 2012) ;
        moto moto = new moto("yamaha", "biz", 2019);
        carro carro = new carro("honda", "civic", 2020);

        caminhao.infos();
        caminhao.acelerar();
        caminhao.freiar();
        System.out.println(" ");
        moto.infos();
        moto.acelerar();
        moto.freiar();
        System.out.println(" ");
        carro.infos();
        carro.acelerar();
        carro.freiar();


    }
}