package aplication;

import model.Conta;

public class Main {
    public static void main(String[] args) {
        
        Conta conta1 = new Conta("Pedro", 1270.00);
        Conta conta2 = new Conta("Carlos", 2320.00);

        conta1.depositar(150);
        conta1.sacar(20);
        conta1.exibirInfo(); // retornar R$1400

        conta2.depositar(680);
        conta2.exibirInfo();  // retornar R$3000
    }
}
