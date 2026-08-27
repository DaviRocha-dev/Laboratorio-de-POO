package aplicacao;

import modelo.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = 
            new ContaBancaria("Ana");


        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo Inicial: "+ conta.getSaldo());;
        conta.depositar(500);
        conta.depositar(200);
        conta.depositar(-100);
        conta.sacar(300);
        conta.sacar(1000);
        System.out.println("Saldo Final: "+ conta.getSaldo());;
    }
}
