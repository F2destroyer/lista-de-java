package vendasistema;

public class Main {
    public static void main(String[] args) {
        Geladeira geladeira = new Geladeira("Frost Free",3000.00,"Brastemp",150,450);
        Lavadora lavadora = new Lavadora("Lavadora",2000.00,"Electrolux",600,12);
        Computador computador = new Computador("Desktop Pro",4000,"dell",2160,"Core i5");
        TV tv = new TV("Smart TV 55",2500,"Samsung",1080,true);
        Endereco endereco1 = new Endereco("Rua das Flores","Centro",120);
        Endereco endereco2 = new Endereco("Avenida Kennedy","Sao cristovao",850);
        Data nascimento = new Data(15,4,1995);
        Data criacao = new Data(10,8,2018);
        Data dataVenda = new Data(2,12,2026);
        ClienteFisica cliente1 = new ClienteFisica("Mariana Alves",endereco1,nascimento,"123.456.789-00");
        ClienteJuridica cliente2 = new ClienteJuridica("Tech Soluções Ltda.",endereco2,criacao,"12.345.678/0001-00");
        Item itemGeladeira = new Item(geladeira,1);
        Item itemLavadora = new Item(lavadora,2);
        Item itemComputador = new Item(computador,2);
        Item itemTV = new Item(tv,1);
        Venda venda1 = new Venda(dataVenda,cliente1);
        Venda venda2 = new Venda(dataVenda,cliente2);
        System.out.println("---------------------------------------------------------");
        geladeira.mostrarInformacoes();
        System.out.println("---------------------------------------------------------");
        lavadora.mostrarInformacoes();
        System.out.println("---------------------------------------------------------");
        computador.mostrarInformacoes();
        System.out.println("---------------------------------------------------------");
        tv.mostrarInformacoes();
        System.out.println("---------------------------------------------------------");
        cliente1.mostraInformacoes();
        System.out.println("---------------------------------------------------------");
        cliente2.mostraInformacoes();
        System.out.println("---------------------------------------------------------");
        System.out.println("adicionando geladeira a venda 1"+venda1.addItem(itemGeladeira));
        System.out.println("adicionando lavadora a venda 1"+venda1.addItem(itemLavadora));
        venda1.mostraVenda();
        System.out.println("---------------------------------------------------------");
        System.out.println("adicionando item computador a venda 2"+venda2.addItem(itemComputador));
        System.out.println("adicionando tv a venda 2"+venda2.addItem(itemTV));
        venda2.mostraVenda();
        System.out.println("---------------------------------------------------------");
        System.out.println("posicao2 venda1"+venda1.pesquisaItem(2).mostraQuantidade());//Consulte a posição 2 da venda1 e exiba as informações do produto encontrado e sua quantidade.
        venda1.pesquisaItem(2).getProduto().mostrarInformacoes();//Consulte a posição 2 da venda1 e exiba as informações do produto encontrado e sua quantidade.
        System.out.println("remocao do item1 da venda1 "+ venda1.removeItem(1));//7
        venda1.mostraVenda();//7
        System.out.println("---------------------------------------------------------");
        System.out.println("consulta da venda1 apos remocao do item1"+venda1.pesquisaItem(1));//7
        System.out.println("adicionando geladeira a venda 1"+venda1.addItem(itemGeladeira));//8
        venda1.mostraVenda();//8
        System.out.println("---------------------------------------------------------");
        System.out.println("tentando adicionar geladeira novamente"+venda1.addItem(itemGeladeira));//9
        venda1.mostraVenda();
        System.out.println("---------------------------------------------------------");
        System.out.println("consultando pos 3 da venda2"+ venda2.pesquisaItem(3));
        System.out.println("removendo pos 3 da venda2"+venda2.removeItem(3));
        venda1.mostraVenda();
        System.out.println("---------------------------------------------------------");
        venda2.mostraVenda();
    }
}
