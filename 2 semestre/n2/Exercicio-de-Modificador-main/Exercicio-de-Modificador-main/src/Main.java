class Main{
    public static void main(String[] args) {
        Livro livro = new Livro("carro voador",35);

        //instanciando o metodo set
        //OBS : no  metodo exibirInfos() eu passei o getAutor
        livro.setAutor("thiago");



        livro.exibirInfos();
    }
}