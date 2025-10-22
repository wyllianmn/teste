public class alimento  extends produto {

    public alimento(String nome,Double preco){
        super(nome, preco);
    }


    public void calcularPrecoFinal(){
    System.out.println("produto : "+nome+"\n" +"valor : " + preco);
   }
}
