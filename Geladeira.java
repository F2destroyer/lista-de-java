package vendasistema;

public class Geladeira extends Cozinha {
    public Geladeira(String nome, double preco, String marca, int potencia, int capacidade) {
        super(nome, preco, marca, potencia, capacidade);
    }
    @Override
    public double calculaPreco(){
        if(capacidade >= 400){
            return 1.1*super.calculaPreco();
        }else{
            return super.calculaPreco();
        }
    }

}
