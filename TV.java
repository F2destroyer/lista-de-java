package vendasistema;

public class TV extends Dispositivo{
    private boolean digital;
    public TV(String nome,double preco,String marca,int resolucao,boolean digital){
        super(nome,preco,marca,resolucao);
        this.digital=digital;
    }
    @Override
    public double calculaPreco(){
        if(digital){
            return 1.08*super.calculaPreco();
        }else{
            return super.calculaPreco();
        }
    }
    @Override
    protected void mostrarInformacoes()
    {
        super.mostrarInformacoes();
        System.out.println("Digital: "+digital);
    }
}
