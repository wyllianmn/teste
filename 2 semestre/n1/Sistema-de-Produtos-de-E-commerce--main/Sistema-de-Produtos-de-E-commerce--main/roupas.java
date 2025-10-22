public class roupas extends produto {

    public roupas(String nome,Double preco){
        super(nome, preco);
    }


    public void calcularPrecoFinal(){
    System.out.println("produto : "+ nome +"\n"+"valor normal : "+ preco +    "\n"      +"valor com desconto : " + (preco - (preco*0.15)));
   }
}
