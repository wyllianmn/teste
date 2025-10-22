public class Livro {
    public String titulo;
    private String autor;
    protected int paginas;


    public Livro(String titulo,int paginas){
        this. titulo = titulo;
        this.paginas = paginas;
    }

    public void exibirInfos(){
        System.out.println("titulo : "+titulo + "\npaginas : " +paginas + "\nautor : "+getAutor());
    }


     //metodos get set
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
