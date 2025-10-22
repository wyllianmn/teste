public class main {
    public static void main(String[]args){
        filme f1 = new filme();
        f1.titulo = "cavalos voadores";
        f1.diretor = "everton";
        f1.anoLancamento =  1900;
        f1.duracao = 2;

        f1.exibirDetalhes();
        System.out.println("----------------------------");
        f1.verificarFilmeClassico(2025, 0);
    }
    
}
