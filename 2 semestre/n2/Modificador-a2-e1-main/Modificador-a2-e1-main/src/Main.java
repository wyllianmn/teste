public class Main  {
    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.exibirInfo("arroz",25);

        System.out.println();

        produto.venderProduto(30);
    }
}