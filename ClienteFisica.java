package vendasistema;

public class ClienteFisica extends Cliente {
    private Data dataNasc;
    private String cpf;
    public ClienteFisica(String nome, Endereco endereco, Data dataNasc, String cpf) {
        super(nome,endereco);
        this.dataNasc=dataNasc;
        this.cpf=cpf;
    }
    @Override
    public void mostraInformacoes() {
        super.mostraInformacoes();
        dataNasc.mostrarData();
        System.out.println("CPF: " + cpf);
    }
}
