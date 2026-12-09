package vendasistema;

public class Dispositivo extends Produto{
    protected int resolucao;
    public Dispositivo(String nome,double preco,String marca,int resolucao){
        super(nome,preco,marca);
        this.resolucao=resolucao;
    }
    @Override
    protected void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Resolucao: "+resolucao);
    }
}
