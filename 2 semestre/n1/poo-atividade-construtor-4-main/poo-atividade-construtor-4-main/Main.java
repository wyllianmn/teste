public class Main{
    public static void main(String[] args) {
        Produto produto1 = new Produto("arroz", 15.0,20);
        Produto produto2 = new Produto("feijão", 10.0);

        produto1.mostrarInfos();
        System.out.println();
        produto2.mostrarInfos();
    }
}