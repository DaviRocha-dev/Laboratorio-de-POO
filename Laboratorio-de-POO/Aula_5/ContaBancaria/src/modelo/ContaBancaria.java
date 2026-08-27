package modelo;

public class ContaBancaria {

    private String titular;
    private double saldo = 0;

      public ContaBancaria(String titular) {
        if (titular != null && !titular.isBlank()) {
            this.titular = titular;
        } else {
            throw new IllegalArgumentException("Titular inválido: não pode ser nulo ou vazio.");
        }
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Deposito realizado com sucesso.");
        } else {
            System.out.println("Não foi possivel realizar o Deposito. Favor inserir um número positivo.");
        }
    }
    
    public boolean sacar(double valor) {
    if (valor > 0 && valor <= saldo) {
        saldo -= valor;
        System.out.println("O Saque foi realizado com sucesso.");
        return true;
    } else {
        System.out.println("O Saque não pode ser realizado.");
        return false;
    }
}
}