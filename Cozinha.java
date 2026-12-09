package vendasistema;

public class Cozinha extends Produto {
    public int potencia;
    public int capacidade;
    public Cozinha(String nome, double preco, String marca, int potencia, int capacidade) {
        super(nome, preco, marca);
        this.potencia= potencia;
        this.capacidade=capacidade;
    }
    @Override
    protected void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Potencia: "+potencia);
        System.out.println("Capacidade: "+capacidade);
    }
}
