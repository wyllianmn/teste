public class quadrado extends forma{
    Double lado;
    public quadrado(Double lado){
        this.lado = lado;
    }

    @Override
    public void calcularArea(){
    System.out.println("area do quadrado: " + lado*lado);
    }
    
}
