package Main;

import java.util.Scanner;

public class App {

    static String mostrarTitulo(String nome, String tipoConta, double saldo) {
        String mensagem = """
                      \n-----------------------------------------------
                      Dados iniciais do cliente:
                      
                      Nome: %s
                      Tipo Conta: %s
                      Saldo Inicial: R$%.2f
                      -----------------------------------------------
                      """;
        return String.format(mensagem, nome, tipoConta, saldo);
    }

    static String mostrarOperacoes() {
        return """
                Operações
                
                1. Consultar saldo
                2. Transferir valor
                3. Receber valor
                4. Sair
                """;
    }

    static String consultarSaldos(double saldo) {
        String consultaSaldo = """
                O seu saldo atualizado é: R$%.2f
                """;
        return String.format(consultaSaldo, saldo);
    }

    static double transferirValor(double saldo, double valor) {
        if (saldo >= valor) {
            saldo -= valor;
        }
        return saldo;
    }

    static double depositarValor(double saldo, double valor) {
        return saldo + valor;
    }

    static void voltarMenu(Scanner sc) {
        System.out.print("\nPressione ENTER para voltar ao menu...");
        sc.nextLine();
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome = "Eduardo Almeida";
        String tipoConta = "Corrente";
        double saldo = 34970.67;
        int opcao = 0;

        String titulo = mostrarTitulo(nome, tipoConta, saldo);
        String operacoes = mostrarOperacoes();

        while (opcao != 4) {
            try {
                System.out.print(titulo);
                System.out.print(operacoes);

                System.out.print("Escolha uma operação: ");
                opcao = sc.nextInt();
                sc.nextLine();

                if (opcao == 1) {
                    System.out.print(consultarSaldos(saldo));
                    voltarMenu(sc);

                } else if (opcao == 2) {
                    System.out.print("Digite o quanto deseja transferir: ");
                    double valorTransferido = sc.nextDouble();
                    double novoSaldo = transferirValor(saldo, valorTransferido);
                    if (novoSaldo != saldo) {
                        saldo = novoSaldo;
                        System.out.println("Transferência realizada!");
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }

                } else if (opcao == 3) {
                    System.out.print("Digite o quanto deseja depositar: ");
                    double valorDepositado = sc.nextDouble();
                    saldo = depositarValor(saldo, valorDepositado);
                    System.out.println("Depósito realizado!");

                } else if (opcao == 4) {
                    System.out.println("Encerrando...");
                    System.exit(0);

                } else {
                    System.out.println("Digite um número válido!");
                }
            } catch (Exception e) {
                System.out.println("Digite um número válido!");
                sc.nextLine();
            }
        }

    }
}
