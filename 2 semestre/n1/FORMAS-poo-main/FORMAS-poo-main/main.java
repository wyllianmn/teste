public class main{
    public static void main(String[]args){
        forma[] formas = new forma[3];

        formas[0] = new quadrado(10.0);
        formas[1] = new retangulo(8.0, 5.0);
        formas[2] = new circulo(6.0);

        for(int i = 0; i < formas.length;i++){
            formas[i].calcularArea();
        }

    }
}