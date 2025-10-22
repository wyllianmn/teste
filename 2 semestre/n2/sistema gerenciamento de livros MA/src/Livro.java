public class Livro {
    public String titulo;
    private String autor;
    protected int paginas;

    public Livro(String titulo,String autor,int paginas){
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public void exibirInfo(){
        System.out.println("titulo: "+ titulo +"\npaginas: "+ paginas+ "\nautor: " + getAutor() );
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
