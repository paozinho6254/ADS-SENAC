package EAD.estruturaDados.lanchonete;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		FilaPedidos filaPedidos = new FilaPedidos();
		int contadorPedidos = 1;
		int opcao = 0;

		do {
			System.out.println("1. Adicionar novo pedido à fila (Enqueue)");
			System.out.println("2. Processar pedido mais antigo (Dequeue)");
			System.out.println("3. Exibir todos os pedidos na fila");
			System.out.println("4. Sair");
			System.out.print("Escolha uma opção: ");

			try {
				opcao = Integer.parseInt(scanner.nextLine());
			} catch (NumberFormatException e) {
				opcao = -1;
			}

			switch (opcao) {
			case 1:
				System.out.print("\nNome do cliente: ");
				String cliente = scanner.nextLine();

				System.out.print("Descrição do pedido (ex: 1 X-Burger, 1 Refrigerante): ");
				String itens = scanner.nextLine();

				Pedido novoPedido = new Pedido(contadorPedidos++, cliente, itens);
				filaPedidos.enqueue(novoPedido);
				System.out.println("Sucesso! " + novoPedido + " adicionado ao final da fila.");
				break;

			case 2:
				Pedido pedidoProcessado = filaPedidos.dequeue();
				if (pedidoProcessado != null) {
					System.out.println("\nPedido processado e entregue: " + pedidoProcessado);
				} else {
					System.out.println("\nFila vazia! Não há pedidos para processar.");
				}
				break;

			case 3:
				filaPedidos.exibirFila();
				break;

				
			case 4:
				System.out.println("\nEncerrando o sistema da lanchonete...");
				break;

			default:
				System.out.println("\nOpção inválida! Digite um número entre 1 e 4.");
			}
		} while (opcao != 4);

		scanner.close();
	}

}