public class carro extends veiculo {
    int portas=4;

    public carro(String marca,String modelo,int ano){
        super(marca,modelo,ano);

    }

    @Override
    public void infos(){
        System.out.println("marca: "+ marca);
        System.out.println("modelo: "+modelo);
        System.out.println("ano" + ano);
        System.out.println("portas : "+ portas);
    }

    public void acelerar(){
    System.out.println("acelerando");
   }

    public void freiar(){
    System.out.println("freiando");
   }
    
}
