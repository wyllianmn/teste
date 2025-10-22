public class Produto {
    public String nome;
    private double preco;
    protected int quantidade;

    public void venderProduto(int unidades){


        if(quantidade < unidades){
            System.out.println("erro nao foi possivel efetuar venda");
        }
        else{
            System.out.println("quantidade apos venda :"+ (quantidade-unidades));
        }

    }

    public void exibirInfo(String nome,int quantidade){
        System.out.println("Produto: "+nome+"\nquantidade atual :"+ quantidade);
    }

}
