package Main;

import java.util.Scanner;

public class App {

    static String mostrarTitulo(String nome, String tipoConta, double saldo) {
        String mensagem = """
                      -----------------------------------------------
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
                
                1. Transferir valor
                2. Receber valor
                3. Sair
                """;
    }

    static String consultarSaldos(double saldo) {
        String consultaSaldo = """
                O seu saldo atualizado é: R$%.2f
                """;
        return String.format(consultaSaldo, saldo);
    }

    // arrumar ainda
    static String voltarMenu() {
        pass;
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

                // terminar funcao voltarMenu, tranferirValor e receberValor
                if (opcao == 1) {
                    System.out.println(consultarSaldos(saldo));
                } else if (opcao == 2) {
                    pass;
                } else if (opcao == 3) {
                    System.out.println("Encerrando...");
                    System.exit(0);
                } else {
                    System.out.println("Digite um número válido!");
                }
            } catch (Exception e) {
                System.out.println("Digite um número válido!");
            }
        }

    }
}
