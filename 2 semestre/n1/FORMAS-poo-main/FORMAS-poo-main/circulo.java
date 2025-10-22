public class circulo extends forma{
     Double raio;
    public circulo(Double raio){
        this.raio = raio;
    }

    @Override
    public void calcularArea(){
        
        System.out.println("area ddo circulo"+ Math.PI*(raio*raio));
    }
    
}
