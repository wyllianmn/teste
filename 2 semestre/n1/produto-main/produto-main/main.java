public class main {
    public static void main(String[]args){
        Produto p1 = new Produto();
        p1.nome = "camiseta";
        p1.preço = 29.90;
        p1.quantidadeEmEstoque = 100;


        p1.exibirInformacao();
        System.out.println("-------------------");
        p1.vender(20);
        p1.reabastecer(300);
        

    }
    
}
