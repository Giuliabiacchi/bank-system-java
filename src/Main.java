

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do titular: ");
        String titular = scanner.nextLine();

        Conta conta = new Conta(titular);

        System.out.println("\nConta criada com sucesso!");
        System.out.println("Titular: " + titular);
        System.out.println("Saldo inicial: R$ " + conta.getSaldo());

        int opcao;

        do{
            System.out.println("\n==================================");
            System.out.println("        SISTEMA BANCARIO             ");
            System.out.println("====================================");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver dados da conta");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();

            switch(opcao){
                case 1:
                    System.out.print("Valor para depositar: ");
                    double deposito = scanner.nextDouble();
                    conta.depositar(deposito);
                    break;

                case 2:
                    System.out.print("Valor para sacar: ");
                    double saque = scanner.nextDouble();
                    conta.sacar(saque);
                    break;

                case 3: 
                    conta.exibirDados();
                    break;
                
                case 0: 
                    System.out.println("\nEncerrando sistema...");
                    System.out.println("Obrigada por usar o Bank System!");
                
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
        scanner.close();
    }
}
