package primeiraAula;

import java.util.Scanner;

public class Desafio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        System.out.println("Informe seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Informe seu saldo: ");
        double saldo = scanner.nextDouble();

        String mensagemInicial = String.format("""
                =======================================
                Bem-vindo ao Banco!
                Nome: %s
                Saldo: R$ %.2f
                =======================================
                """,nome,saldo);
        System.out.println(mensagemInicial);

        String mensagemOperacoes = """
                    
                    Operações:
                    
                    1. Visualizar saldo atual
                    2. Receber um valor
                    3. Transferir um valor
                    4. Sair
                    
                    Informe a operação que deseja realizar:
                    """;

        while(opcao != 4){
            System.out.println(mensagemOperacoes);
            opcao = scanner.nextInt();

            if(opcao == 1){
                System.out.println("Seu saldo atual é: R$ "+saldo);
            }else if (opcao == 2){
                System.out.println("Digite o valor a receber: ");
                double valor = scanner.nextDouble();

                saldo += valor;
                System.out.println("Saldo atualizado: R$ "+saldo);

            }else if (opcao == 3){
                System.out.println("Digite o valor a transferir: ");
                double valor = scanner.nextDouble();
                if(valor > saldo){
                    System.out.println("Não há saldo suficiente para realizar a transferência.");
                }else{
                    saldo -= valor;
                    System.out.println("Saldo atualizado: R$ "+saldo);
                }
            }else if (opcao == 4) {
                System.out.println("Você saiu do programa");
            }else{
                System.out.println("Opção inválida! Tente novamente.");
            }
        }
        scanner.close();

    }
}
