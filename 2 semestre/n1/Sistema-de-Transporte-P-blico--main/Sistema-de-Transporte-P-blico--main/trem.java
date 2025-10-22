public class trem extends transporte {
         int distancia;
    public trem(Double tarifaBase){
        super(tarifaBase);
    }

    public void calcularTarifa(int distancia) {
        System.out.println("valor da tarifa de trem : " + (tarifaBase+( distancia*0.8)));
    }
    
}
