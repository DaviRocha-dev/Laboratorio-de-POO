package src.model;

public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido. O preço deve ser maior que zero.");
        }

    }

    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.estoque += quantidade;
        } else {
            System.out.println("Quantidade inválida. A quantidade deve ser maior que zero.");
        }
    }

    public boolean vender(int quantidade){
        if (quantidade > 0  && quantidade <= estoque){
            estoque -= quantidade;
            return true;
        } else {
            System.out.println("Quantidade inválida.");
            return false;
        }
        }

        public double calcularValorTotalEmEstoque() {
            return preco * estoque;
        }

    
    }

