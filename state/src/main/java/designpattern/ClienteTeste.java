package designpattern;

import java.util.Scanner;

public class ClienteTeste {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENU DO PEDIDO ===");
            System.out.println("1 - Submeter pedido");
            System.out.println("2 - Aprovar pagamento");
            System.out.println("3 - Enviar pedido");
            System.out.println("4 - Cancelar pedido");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    pedido.submeterPedido();
                    break;
                case 2:
                    pedido.aprovarPagamento();
                    break;
                case 3:
                    pedido.enviarPedido();
                    break;
                case 4:
                    pedido.cancelarPedido();
                    break;
                case 5:
                    System.out.println("Encerrando o programa...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}