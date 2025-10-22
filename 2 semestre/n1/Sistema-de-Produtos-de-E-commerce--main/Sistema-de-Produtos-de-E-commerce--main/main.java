public class main {
    public static void main(String[]args){
        alimento alimento = new alimento("banana", 15.0);

        alimento.calcularPrecoFinal();

        System.out.println("=======================");

        roupas roupas = new roupas("calça", 90.0);

        roupas.calcularPrecoFinal();


        System.out.println("=======================");

        eletronico eletronico = new eletronico("mouse", 200.0);

        eletronico.calcularPrecoFinal();
    }
    
}
