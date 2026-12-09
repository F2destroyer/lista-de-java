package vendasistema;

public class Cliente {
    protected String nome;
    protected Endereco endereco;
    public Cliente(String nome, Endereco endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }
    protected void mostraNome(){
        System.out.println("Nome: " + nome);
    }
    protected void mostraEndereco(){
        System.out.println("Endereco: ");
        endereco.mostraEndereco();
    }
    protected void mostraInformacoes(){
        System.out.println("Nome: " + nome);
        mostraEndereco();
    }
}
