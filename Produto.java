package vendasistema;

public class Produto {
    protected String nome;
    protected double preco;
    protected String marca;

    public Produto(String nome, double preco, String marca) {
        this.nome = nome;
        this.preco = preco;
        this.marca = marca;
    }
    protected double calculaPreco() {
        return this.preco;
    }
    protected void mostrarInformacoes(){
        System.out.println("Nome: " + nome);
        System.out.println("Marca: " + marca);
    }
}
