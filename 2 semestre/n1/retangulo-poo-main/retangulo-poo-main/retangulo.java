//Crie uma classe chamada Retangulo com os seguintes:
//• atributos: double altura; double largura
//• método: calcularArea; calcularPerimetro; exibirArea; exibirPerimetro

public class retangulo{
    double altura;
    double largura;

    public void calcularArea(){
          System.out.println("tamanho da area "+altura * largura);
        
    }
    public void calcularPerimetro(){
          System.out.println("tamanho do perimetro "+ (altura + largura )*2);
        
    }
    public void exibirinfo(){
        
        System.out.format( "Altura: %.2f\nLargura:%.2f\n ", altura, largura);
    }
}