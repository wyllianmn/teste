public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.setPreco(20.50);

        produto.nome = "arroz";
        produto.quantidade = 20;

        produto.venderProduto(19);
        produto.exibitInfos();


    }
}