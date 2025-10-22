//03) Crie uma classe chamada Filme com os seguintes:
//• atributos: String titulo; String diretor; int anoLancamento; double
//duracao (em horas)
//• método: exibirDetalhes; verificarFilmeClassico(lançado a mais de 30
//anos)

public class filme{
    String titulo;
    String diretor;
    int anoLancamento;
    int duracao;

    public void exibirDetalhes(){
        System.out.println("titulo: "+titulo);
        System.out.println("diretor: "+diretor);
        System.out.println("ano de lançamento: "+anoLancamento);
        System.out.println("duração do filme: "+duracao+" horas");

    }
    public void verificarFilmeClassico(int anoAtual,int VFC){
        anoAtual = 2025;
        VFC = anoAtual - anoLancamento;

        if (VFC>= 30){
            System.out.println("este filme e classico");

        }
        else{
            System.out.println("filme e atual");
        }
        

    }

}