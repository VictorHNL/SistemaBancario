import java.util.Scanner;

public class Main {

    public static void mostrarMenu() {

        System.out.println("\n----------- MENU -----------");
        System.out.println("1 - Ver saldo");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Histórico de transações");
        System.out.println("5 - Sair");
        System.out.println("----------------------------");

    }

    public static void menuSaldo(double saldo) {

        System.out.printf("Saldo atual: R$ %.2f%n", saldo);

    }

//    public static double menuDeposito(Scanner scanner, double saldo) {
//
//        System.out.print("Digite o valor do depósito: R$ ");
//        double valorDepositado = scanner.nextDouble();
//
//        if (valorDepositado <= 0) {
//
//            System.out.println("Valor inválido!");
//
//        } else {
//
//            saldo += valorDepositado;
//
//            System.out.println("Depósito realizado com sucesso!");
//            System.out.printf("Valor depositado: R$ %.2f%n", valorDepositado);
//            System.out.printf("Saldo atualizado: R$ %.2f%n", saldo);
//
//        }
//
//        return saldo;
//    }

//    public static double menuSaque(Scanner scanner, double saldo) {
//
//        System.out.print("Digite o valor do saque: R$ ");
//        double valorSacado = scanner.nextDouble();
//
//        if (valorSacado <= 0) {
//
//            System.out.println("Valor inválido!");
//
//        } else if (valorSacado > saldo) {
//
//            System.out.println("Saldo insuficiente!");
//            System.out.printf("Seu saldo atual é: R$ %.2f%n", saldo);
//
//        } else {
//
//            saldo -= valorSacado;
//
//            System.out.println("Saque realizado com sucesso!");
//            System.out.printf("Valor sacado: R$ %.2f%n", valorSacado);
//            System.out.printf("Saldo restante: R$ %.2f%n", saldo);
//
//        }
//
//        return saldo;
//    }

    public static void menuHistorico(String[] historico, int indiceHistorico) {

        System.out.println("\n===== HISTÓRICO DE TRANSAÇÕES =====");

        if (indiceHistorico == 0) {

            System.out.println("Nenhuma transação realizada.");

        } else {

            for (int i = 0; i < indiceHistorico; i++) {

                System.out.println((i + 1) + " - " + historico[i]);

            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double saldo = 0;
        boolean sistema = true;

        String[] historico = new String[100];
        int indiceHistorico = 0;

        System.out.println("==================================");
        System.out.println("      SISTEMA BANCÁRIO JAVA");
        System.out.println("==================================");

        while (sistema) {

            mostrarMenu();

            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();

            System.out.println();

            switch (opcao) {

                case 1:

                    menuSaldo(saldo);

                    break;

                case 2:

                    System.out.print("Digite o valor do depósito: R$ ");
                    double valorDeposito = scanner.nextDouble();

                    if (valorDeposito <= 0) {

                        System.out.println("Valor inválido!");

                    } else {

                        saldo += valorDeposito;

                        historico[indiceHistorico] =
                                String.format("Depósito de R$ %.2f", valorDeposito);

                        indiceHistorico++;

                        System.out.println("Depósito realizado com sucesso!");
                        System.out.printf("Saldo atualizado: R$ %.2f%n", saldo);

                    }

                    break;

                case 3:

                    System.out.print("Digite o valor do saque: R$ ");
                    double valorSaque = scanner.nextDouble();

                    if (valorSaque <= 0) {

                        System.out.println("Valor inválido!");

                    } else if (valorSaque > saldo) {

                        System.out.println("Saldo insuficiente!");
                        System.out.printf("Seu saldo atual é: R$ %.2f%n", saldo);

                    } else {

                        saldo -= valorSaque;

                        historico[indiceHistorico] =
                                String.format("Saque de R$ %.2f", valorSaque);

                        indiceHistorico++;

                        System.out.println("Saque realizado com sucesso!");
                        System.out.printf("Saldo restante: R$ %.2f%n", saldo);

                    }

                    break;

                case 4:

                    menuHistorico(historico, indiceHistorico);

                    break;

                case 5:

                    System.out.println("Encerrando sistema...");
                    sistema = false;

                    break;

                default:

                    System.out.println("Opção inválida! Tente novamente.");

            }
        }

        scanner.close();
    }
}