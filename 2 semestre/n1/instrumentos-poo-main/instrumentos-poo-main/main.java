public class main{
    public static void main(String[]args){

        instrumento[] ins = new instrumento[3];

        ins[0]= new violao();
        ins[1]= new bateria();
        ins[2]= new piano();

        for (int i = 0; i < ins.length;i ++){
            ins[i].tocar();
        }
        

    }
}