public class Cachorro extends Animal{
       String raca;
    public Cachorro(String nome,Double peso,String raca){
        super(nome, peso);
        this.raca = raca;
    }

    public void mostrarInfos(){
        System.out.println(nome+"\n"+peso+"\n"+raca);
    }
    
}
