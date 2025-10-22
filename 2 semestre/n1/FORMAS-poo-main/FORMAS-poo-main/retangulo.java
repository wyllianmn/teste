public class retangulo extends forma{
      Double base;
      Double altura;
    public retangulo(Double base,Double altura){
        this.base = base;
        this.altura = altura;

    }

    public void calcularArea(){
        System.out.println("area do retangulo: "+base*altura);
    }
    
}
