public class transporte {
    Double tarifaBase;

    public transporte(Double tarifaBase){
        this.tarifaBase = tarifaBase;
    }

    public void calcularTarifa() {
        System.out.println("valor da tarifa : " + tarifaBase);
    }
    
}
