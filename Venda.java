package vendasistema;

public class Venda {
    private String meremova;
    private Data data;
    private Cliente cliente;
    private Item item1;
    private Item item2;
    private double precototal;
    public Venda(Data data, Cliente cliente) {
        this.data = data;
        this.cliente = cliente;
    }

    public double calculaTotal(){
        if((this.item1==null)&&(this.item2==null)){
            precototal = 0;
            return 0;
        } else if (this.item1!=null&&this.item2==null) {
            precototal = this.item1.calculaPreco();
            return this.item1.calculaPreco();
        } else if (this.item2!=null&&this.item1==null) {
            precototal =  this.item2.calculaPreco();
            return this.item2.calculaPreco();
        }else{
            precototal = this.item1.calculaPreco()+this.item2.calculaPreco();
            return this.item1.calculaPreco()+this.item2.calculaPreco();
        }
    }
    public boolean addItem(Item newItem) {
        if (newItem == null) {
            return false;
        }
        if (this.item1 == null) {
            this.item1 = newItem;
            calculaTotal();
            return true;
        }
        if (this.item2 == null) {
            this.item2 = newItem;
            calculaTotal();
            return true;
        }
        System.out.println("os dois objetos estao inicializados");
        System.out.println("<<< isso aqui eh pra dar false");
        return false;
    }
    public boolean removeItem(int posicao){
        if(posicao==2||posicao==1){
            if((this.item1!=null)&&(posicao==1)){
                this.item1 = null;
                return true;
            }
            if((this.item2!=null)&&(posicao==2)){
                this.item2 = null;
            }   return true;
        }else{
            return false;
        }
    }
    public Item pesquisaItem(int posicao){
        if(posicao==2||posicao==1){
            if((this.item1!=null)&&(posicao==1)){
                return this.item1;
            } else if ((this.item2!=null)&&(posicao==2)) {
                return this.item2;
            }
        }else{
            return null;
        }
        return null;
    }
    public void mostraVenda(){
        data.mostrarData();
        cliente.mostraInformacoes();
        if(this.item1!=null){
            System.out.println("info do item 1: ");
            System.out.println("quantidade do item 1: "+item1.mostraQuantidade());
            item1.getProduto().mostrarInformacoes();
            System.out.println("subtotal do item 1: "+item1.getProduto().calculaPreco());
        }
        if(this.item2!=null){
            System.out.println("info do item 2: ");
            System.out.println("quantidade do item 2: "+item2.mostraQuantidade());
            item2.getProduto().mostrarInformacoes();
            System.out.println("subtotal do item 2: "+item2.getProduto().calculaPreco());
        }
        System.out.println("preco total: "+this.calculaTotal());
    }
}
