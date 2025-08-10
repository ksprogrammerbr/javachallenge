package com.conversor;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsultaAPI consulta = new ConsultaAPI();

        while (true) {
            exibirMenu();
            try {
                int opcao = scanner.nextInt();
                if (opcao == 7) {
                    System.out.println("Saindo do programa. Até logo!");
                    break;
                }
                if (opcao < 1 || opcao > 7) {
                    System.out.println("Opção inválida. Tente novamente.");
                    continue;
                }

                System.out.print("Digite o valor que deseja converter: ");
                double valor = scanner.nextDouble();

                String moedaOrigem = "";
                String moedaDestino = "";

                switch (opcao) {
                    case 1:
                        moedaOrigem = "USD";
                        moedaDestino = "ARS";
                        break;
                    case 2:
                        moedaOrigem = "ARS";
                        moedaDestino = "USD";
                        break;
                    case 3:
                        moedaOrigem = "USD";
                        moedaDestino = "BRL";
                        break;
                    case 4:
                        moedaOrigem = "BRL";
                        moedaDestino = "USD";
                        break;
                    case 5:
                        moedaOrigem = "USD";
                        moedaDestino = "COP";
                        break;
                    case 6:
                        moedaOrigem = "COP";
                        moedaDestino = "USD";
                        break;
                }

                TaxasDeCambio taxas = consulta.obterTaxasDeCambio(moedaOrigem);
                Double taxaConversao = taxas.conversion_rates().get(moedaDestino);

                if (taxaConversao != null) {
                    double valorConvertido = valor * taxaConversao;
                    System.out.printf("O valor de %.2f %s corresponde a %.2f %s%n%n",
                            valor, moedaOrigem, valorConvertido, moedaDestino);
                } else {
                    System.out.println("Não foi possível encontrar a taxa de conversão para " + moedaDestino);
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next(); // Limpa o buffer do scanner
            } catch (RuntimeException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("***************************************************");
        System.out.println("Seja bem-vindo(a) ao Conversor de Moedas!");
        System.out.println("1) Dólar => Peso argentino");
        System.out.println("2) Peso argentino => Dólar");
        System.out.println("3) Dólar => Real brasileiro");
        System.out.println("4) Real brasileiro => Dólar");
        System.out.println("5) Dólar => Peso colombiano");
        System.out.println("6) Peso colombiano => Dólar");
        System.out.println("7) Sair");
        System.out.print("Escolha uma opção válida: ");
        System.out.println("***************************************************");
    }
}
