public class Main {
    public static void main(String[] args) {
        chamadaAluno chamada = new chamadaAluno();

        chamada.exibirDados("leo","202501-50");

        //chamar a instancia chamada e passar o metodo para modificar a idade
        chamada.setIdade(10);
        //chamar a instancia chamada e passar o medoto get para validar a idade do aluno
        chamada.getValidarIdade();
    }
}