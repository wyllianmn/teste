public class Filme {
    String titulo;
    String diretor;
    int duracao;

    public Filme(String titulo,String diretor,int duracao){
        this.titulo = titulo;
        this.diretor = diretor;
        this.duracao = duracao;
    }

    public Filme(String titulo){
        this.titulo = titulo;
        this.diretor = "diretor desconhecido";
        this.duracao = 120;
    }

    public void mostrarInfos(){
        System.out.println(titulo+"\n"+diretor+"\n"+duracao+" minutos");
    }


}
