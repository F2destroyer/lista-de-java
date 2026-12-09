package vendasistema;

public class Endereco {
    private String rua;
    private String bairro;
    private int num;
    public Endereco(String rua, String bairro, int num) {
        this.rua = rua;
        this.bairro = bairro;
        this.num = num;
    }
    public void mostraEndereco() {
        System.out.println("Rua: " + rua);
        System.out.println("Numero: " + num);
        System.out.println("Bairro: " + bairro);
    }
}
