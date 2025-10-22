class cachorro extends animal {

    public cachorro (String nome){
        super(nome);


    }
    @Override
    public void fazersom(){
        System.out.println("latir");
    }
   public void mostrarnome(){
    System.out.println(nome);
   }
    
}
