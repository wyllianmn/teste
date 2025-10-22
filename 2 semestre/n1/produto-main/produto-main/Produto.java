//02) Crie uma classe chamada Produto com os seguintes:
///• atributos: String nome; double preco; int quantidadeEmEstoque
//• método: vender; reabastecer; exibirInformacao


public class Produto{
    String nome;
    Double preço;
    int quantidadeEmEstoque;

    public void vender(int quantV){
        quantidadeEmEstoque -= quantV;
        System.out.println("foi vendido "+quantV+" "+ nome+"\n"+"agora temos "+quantidadeEmEstoque+" no estoque");

    }
    public void reabastecer(int quantidade){
        quantidadeEmEstoque += quantidade;
        System.out.println("O produto "+ nome+"foi reabastecido com sucesso!!"+"\n"+"agora temos "+quantidadeEmEstoque+" no estoque");


    }
    public void exibirInformacao(){
        System.out.format("nome do produto: %s\n preço: %.2f\n quantidade em estoque: %d\n",nome,preço,quantidadeEmEstoque);

    }

}