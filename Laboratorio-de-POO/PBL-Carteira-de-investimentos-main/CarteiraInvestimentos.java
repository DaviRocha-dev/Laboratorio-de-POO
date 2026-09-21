import java.util.ArrayList;
import java.util.List;

public class CarteiraInvestimentos {

    private Cliente cliente;
    private List<Posicao> posicoes;

    public CarteiraInvestimentos(Cliente cliente) {
        this.cliente = cliente;
        this.posicoes = new ArrayList<>();
    }

    public void adicionarPosicao(Ativo ativo, int quantidade) {
        posicoes.add(new Posicao(ativo, quantidade));
    }

    public double calcularPatrimonio() {
        double total = 0.0;
        for (Posicao p : posicoes) {
            total += p.calcularValor();
        }
        return total;
    }

    public void exibirResumo() {
        System.out.println("CARTEIRA DE INVESTIMENTOS");
        System.out.println();
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println();

        if (posicoes.isEmpty()) {
            System.out.println("Nenhuma posicao cadastrada.");
            System.out.println();
        } else {
            for (Posicao p : posicoes) {
                Ativo atv = p.getAtivo();
                System.out.println("Ativo: " + atv.getCodigo() + " - " + atv.getNome());
                System.out.println("Quantidade: " + p.getQuantidade());
                System.out.printf("Preco atual: R$ %.2f%n", atv.getPrecoAtual());
                System.out.printf("Valor da posicao: R$ %.2f%n", p.calcularValor());
                System.out.println();
            }
        }

        System.out.printf("Patrimonio total: R$ %.2f%n", calcularPatrimonio());
    }

    public List<Posicao> getPosicoes() {
        return posicoes;

    }

}


