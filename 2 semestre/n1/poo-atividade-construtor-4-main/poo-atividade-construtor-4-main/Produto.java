public class Produto {
    String nome;
    Double preco;
    int quantidade;

    public Produto(String nome,Double preco,int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;

    }

    public Produto(String nome,Double preco){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 1;

    }

    public void mostrarInfos(){
        System.out.println("produto : "+nome+"\n"+"valor : "+preco+"\n"+"quantidade : "+quantidade);
    }
}
