package src.aplicacao;
import src.model.Produto;

public class Main {
    public static void main(String[] args) {

        Produto produto = new Produto("Notebook", 3500, 10);

        System.out.println("Nome: " + produto.getNome());
        System.out.println("Preco: " + produto.getPreco());
        System.out.println("Estoque: " + produto.getEstoque());

        produto.setPreco(3200);
        System.out.println("Novo Preco: " + produto.getPreco());

        produto.adicionarEstoque(5);
        produto.adicionarEstoque(-10);
        System.out.println("Novo Estoque: " + produto.getEstoque());

        System.out.println("Venda realizada: " + produto.vender(3) + " | Estoque atual: " + produto.getEstoque());
        System.out.println("Valor total em estoque: " + produto.calcularValorTotalEmEstoque());

    }
}