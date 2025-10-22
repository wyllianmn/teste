public class main {
    public static void main(String[] args) {
        pessoa p1 = new pessoa();
        p1.nome = "Aurora";
        p1.idade = 19;
        p1.altura = 1.75f;
        p1.nacionalidade = "Brasileiro";
 
        p1.info();
        System.out.println("========================================");
        p1.anv();
    }
}
