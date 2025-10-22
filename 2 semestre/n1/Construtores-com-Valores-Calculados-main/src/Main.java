public class Main {
    public static void main(String[] args) {
        Funcionario funcionario1 = new Funcionario("marcelo",10000.0);
        Funcionario funcionario2 = new Funcionario("maria");

        funcionario1.mostra();
        System.out.println();
        funcionario2.mostra();


    }
}