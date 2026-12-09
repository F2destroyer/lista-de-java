package vendasistema;

public class ClienteJuridica extends Cliente{
    private Data dataCriacao;
    private String cnpj;
    public ClienteJuridica(String nome, Endereco endereco, Data dataCriacao, String cnpj) {
        super(nome,endereco);
        this.dataCriacao = dataCriacao;
        this.cnpj = cnpj;
    }
    @Override
    public void mostraInformacoes() {
        super.mostraInformacoes();
        dataCriacao.mostrarData();
        System.out.println("CNPJ: " + cnpj);
    }
}
