package vendasistema;

public class Item {
    private Produto produto;
    private int quantidade;
    private double precoTotal;
    public Item(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoTotal = produto.calculaPreco()*quantidade;
    }

    public double calculaPreco(){
        return produto.calculaPreco()*quantidade;
    }
    public int mostraQuantidade(){
        return quantidade;
    }
    public Produto getProduto() {
        return produto;
    }
}
