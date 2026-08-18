package model;

public class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor){
        saldo += valor;
    }

    public void sacar(double valor){
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("não foi possível realizar o saque1");
        }
    }

    public double consultarSaldo(){
        return saldo;
    }

    public void exibirInfo(){
        System.out.println("==========================");
        System.out.println("titular: " +  titular);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }
}
