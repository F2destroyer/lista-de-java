package vendasistema;

public class Lavadora extends Cozinha{
    public Lavadora(String nome, double preco, String marca, int potencia, int capacidade) {
        super(nome, preco, marca, potencia, capacidade);
    }
    @Override
    public double calculaPreco(){
        if(capacidade>=12){
            return 0.95*super.calculaPreco();
        }else{
            return super.calculaPreco();
        }
    }

}
