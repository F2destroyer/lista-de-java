package vendasistema;

public class Computador extends Dispositivo{
    private String processador;
    public Computador(String nome,double preco,String marca,int resolucao,String processador){
        super(nome,preco,marca,resolucao);
        this.processador=processador;
    }
    public double calculaPreco(){
        if(resolucao >= 2160){
            return 300+super.calculaPreco();
        }else{
            return super.calculaPreco();
        }
    }
    @Override
    protected void mostrarInformacoes()
    {
        super.mostrarInformacoes();
        System.out.println("Processador: "+processador);
    }
}
