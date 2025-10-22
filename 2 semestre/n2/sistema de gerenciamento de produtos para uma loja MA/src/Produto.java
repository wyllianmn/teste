public class Produto {
    public String nome;
    private double preco;
    protected int quantidade;

    public void venderProduto(int unidades){
       if(quantidade>unidades){
           quantidade -= unidades;
       }
       else {
           System.out.println("error");
       }
    }

    public void exibitInfos(){

        System.out.println("produto: "+nome+"\nquantidade atual: "+quantidade + "\npreço: "+getPreco());
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
