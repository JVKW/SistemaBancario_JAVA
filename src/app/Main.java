package app;

import java.util.Scanner;

import model.Conta;
import service.Banco;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();

        int opcao;
        do {
            System.out.println("\n=== SISTEMA BANCÁRIO ===");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Consultar saldo");
            System.out.println("5 - Sair");

            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch(opcao) {
                case 1:

                    System.out.print("Número da conta: ");
                    int numero = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Titular: ");
                    String titular = sc.nextLine();

                    Conta novaConta = new Conta(numero, titular);
                    banco.adicionarConta(novaConta);

                    System.out.println("Conta criada!");
                    break;

                case 2:
                    System.out.print("Número da conta: ");
                    numero = sc.nextInt();

                    Conta contaDeposito = banco.buscarConta(numero);
                    if(contaDeposito != null) {
                        System.out.print("Valor: R$ ");
                        double valor = sc.nextDouble();

                        contaDeposito.depositar(valor);
                        System.out.println("Depósito realizado!");

                    } else {
                        System.out.println("Conta não encontrada.");

                    }

                    break;

                case 3:
                    System.out.print("Número da conta: ");
                    numero = sc.nextInt();

                    Conta contaSaque = banco.buscarConta(numero);
                    if(contaSaque != null) {

                        System.out.print("Valor: R$ ");
                        double valor = sc.nextDouble();

                        if(contaSaque.sacar(valor)) {
                            System.out.println("Saque realizado!");
                        } else {
                            System.out.println("Saldo insuficiente!");
                        }

                    } else {
                        System.out.println("Conta não encontrada.");

                    }

                    break;

                case 4:
                    System.out.print("Número da conta: ");
                    numero = sc.nextInt();

                    Conta contaConsulta = banco.buscarConta(numero);

                    if(contaConsulta != null) {

                        System.out.println("Titular: " +
                                contaConsulta.getTitular());

                        System.out.println("Saldo: R$ " +
                                contaConsulta.getSaldo());

                    } else {
                        System.out.println("Conta não encontrada.");

                    }

                    break;

                case 5:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");

            }

        } while(opcao != 5);

        sc.close();
    }
}