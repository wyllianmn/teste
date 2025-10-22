public class main{
    public static void main(String[] args) {
        gerente ger = new gerente("marcos", 1200.00 );
        engenheiro eng = new engenheiro("carlão",1200.00);
        estagiario est = new estagiario("leandro",1200.00);

        ger.mostarInfo();
        eng.mostarInfo();
        est.mostarInfo();
        


    }
}