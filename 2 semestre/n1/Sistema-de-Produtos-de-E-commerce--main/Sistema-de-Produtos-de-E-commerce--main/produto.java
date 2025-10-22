public class produto{ 
   String nome;
   Double preco;

   public produto(String nome,Double preco){
    this.nome = nome;
    this.preco = preco;
   }

   public void calcularPrecoFinal(){
    System.out.println("preço : " + preco);
   }
}