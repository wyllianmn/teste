public class veiculo {
   String marca;
   String modelo;
   int ano;

   public veiculo(String marca,String modelo,int ano){
    this.marca = marca;
    this.modelo = modelo;
    this.ano = ano;

   }

   public void infos(){
    System.out.println("marca ");
    System.out.println("modelo");
    System.out.println("ano");
   }

   public void acelerar(){
    System.out.println("acelerando");
   }

    public void freiar(){
    System.out.println("freiando");
   }
    
}
