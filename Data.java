package vendasistema;

public class Data {
    private int dia;
    private int mes;
    private int ano;
    public Data(int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }
    public void mostrarData() {
        System.out.println("Dia/mes/ano: " + dia+"/"+ mes+"/"+ano);
    }
}
