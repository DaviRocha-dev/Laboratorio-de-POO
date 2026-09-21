public class Main {
    public static void main(String[] args) {
        

        Cliente cliente1 = new Cliente("Ana Silva", "123.456.789-00");

        Ativo ativo1 = new Ativo("PETR4", "Petrobras PN", 32.5);
        Ativo ativo2 = new Ativo("ITUB4", "Itaú Unibanco PN", 38.00);
        Ativo ativo3 = new Ativo("VALE3", "Vale", 62.00);

        CarteiraInvestimentos carteira = new CarteiraInvestimentos(cliente1);

        carteira.adicionarPosicao(ativo1, 100);
        carteira.adicionarPosicao(ativo2, 50);
        carteira.adicionarPosicao(ativo3, 20);

        carteira.exibirResumo();

        Posicao posicao = carteira.getPosicoes().get(0);

        posicao.vender(10);
        posicao.vender(1000);

        carteira.exibirResumo();
    }
}
