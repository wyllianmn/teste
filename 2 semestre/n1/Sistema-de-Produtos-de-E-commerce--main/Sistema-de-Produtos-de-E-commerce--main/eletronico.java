public class eletronico extends produto {

    public eletronico(String nome,Double preco){
        super(nome, preco);
    }


    public void calcularPrecoFinal(){
    System.out.println("produto : " + nome +"\n"+"valor normal : " + preco +   "\n"+  "valor com desconto : " + (preco - (preco*0.1)));
   }
}
