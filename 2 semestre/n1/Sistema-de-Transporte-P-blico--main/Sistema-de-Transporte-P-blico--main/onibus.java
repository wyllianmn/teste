public class onibus extends transporte {
    int distancia;
    
    public onibus(Double tarifaBase){
        super(tarifaBase);
    }

    public void calcularTarifa(int distancia) {
        System.out.println("valor da tarifa de onibus : " + (tarifaBase+ (distancia*0.5)));
    }
    
}
