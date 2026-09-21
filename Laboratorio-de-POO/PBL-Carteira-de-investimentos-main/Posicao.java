public class Posicao {

    private Ativo ativo;
    private int quantidade;

   public Posicao(Ativo ativo, int quantidade) {
    this.ativo = ativo;
    this.quantidade = quantidade;
   } 

   public Ativo getAtivo() {
    return ativo;
   }

   public int getQuantidade() {
    return quantidade;
   }

    public void vender(int quantidade) {
     if (quantidade <= 0 || quantidade > this.quantidade) {
      System.out.println("Venda nao realizada.");
      return;
    }

     this.quantidade -= quantidade;
    }

   public double calcularValor() {
    return ativo.getPrecoAtual() * quantidade;

   }
    
}
