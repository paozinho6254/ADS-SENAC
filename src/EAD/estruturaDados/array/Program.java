package EAD.estruturaDados.array;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Informe a capacidade máxima do vetor: ");
		int capacidade = scanner.nextInt();

		while (capacidade <= 0) {
			System.out.print("Capacidade inválida. Digite um valor maior que zero: ");
			capacidade = scanner.nextInt();
		}

		VetorManual vetor = new VetorManual(capacidade);
		int opcaoPrincipal;

		do {
			System.out.println("\n1. Inserir elementos em um vetor");
			System.out.println("2. Pesquisar um elemento no vetor");
			System.out.println("3. Excluir um elemento do vetor");
			System.out.println("4. Imprimir o vetor");
			System.out.println("5. Encerrar o programa");
			System.out.print("Escolha uma opção: ");
			opcaoPrincipal = scanner.nextInt();

			switch (opcaoPrincipal) {
			case 1:
				System.out.println("\nInsira um elemento");
				System.out.println("1. Na próxima posição livre do vetor");
				System.out.println("2. Na posição informada");
				System.out.print("Escolha uma subopção: ");
				int subInserir = scanner.nextInt();

				if (subInserir == 1) {
					System.out.print("Digite o elemento (inteiro) a ser inserido: ");
					int elem = scanner.nextInt();
					if (vetor.inserirNoFinal(elem)) {
						System.out.println("Elemento " + elem + " inserido com sucesso!");
					} else {
						System.out.println("Aviso: O vetor está cheio! Não foi possível inserir o elemento.");
					}
				} else if (subInserir == 2) {
					System.out.print("Digite o elemento (inteiro) a ser inserido: ");
					int elem = scanner.nextInt();
					System.out.print("Digite a posição (índice) desejada: ");
					int pos = scanner.nextInt();
					if (vetor.inserirNaPosicao(pos, elem)) {
						System.out.println("Elemento " + elem + " inserido na posição " + pos + " com sucesso!");
					}
				} else {
					System.out.println("Subopção inválida!");
				}
				break;

			case 2:
				System.out.println("\n--- Pesquisar Elemento ---");
				System.out.println("1. Pelo elemento informado");
				System.out.println("2. Pela posição do vetor");
				System.out.print("Escolha uma subopção: ");
				int subPesquisar = scanner.nextInt();

				if (subPesquisar == 1) {
					System.out.print("Digite o elemento que deseja pesquisar: ");
					int elemBusca = scanner.nextInt();
					int indiceEncontrado = vetor.pesquisarPorElemento(elemBusca);
					if (indiceEncontrado != -1) {
						System.out.println(
								"Elemento " + elemBusca + " encontrado na posição (índice): " + indiceEncontrado);
					} else {
						System.out.println("Elemento " + elemBusca + " não foi encontrado no vetor.");
					}
				} else if (subPesquisar == 2) {
					System.out.print("Digite a posição (índice) que deseja consultar: ");
					int posBusca = scanner.nextInt();
					Integer valorEncontrado = vetor.pesquisarPorPosicao(posBusca);
					if (valorEncontrado != null) {
						System.out.println("Elemento na posição " + posBusca + ": " + valorEncontrado);
					} else {
						System.out.println("Posição inválida ou sem elemento armazenado.");
					}
				} else {
					System.out.println("Subopção inválida!");
				}
				break;

				
			case 3:
				System.out.println("\nExcluir Elemento");
				System.out.println("1. Excluir o elemento informado");
				System.out.println("2. Excluir o elemento que está na posição informada");
				System.out.print("Escolha uma subopção: ");
				int subExcluir = scanner.nextInt();

				if (subExcluir == 1) {
					System.out.print("Digite o elemento que deseja excluir: ");
					int elemExcluir = scanner.nextInt();
					if (vetor.excluirPorElemento(elemExcluir)) {
						System.out.println("Elemento " + elemExcluir + " removido com sucesso!");
					} else {
						System.out.println("Elemento " + elemExcluir + " não encontrado no vetor.");
					}
				} else if (subExcluir == 2) {
					System.out.print("Digite a posição (índice) do elemento a ser excluído: ");
					int posExcluir = scanner.nextInt();
					if (vetor.excluirPorPosicao(posExcluir)) {
						System.out.println("Elemento da posição " + posExcluir + " removido com sucesso!");
					} else {
						System.out.println("Posição inválida! Não foi possível excluir.");
					}
				} else {
					System.out.println("Subopção inválida!");
				}
				break;

			case 4:
				System.out.println();
				vetor.imprimir();
				break;

			case 5:
				System.out.println("Encerrando o programa...");
				break;

			default:
				System.out.println("Opção inválida! Tente novamente.");
			}
		} while (opcaoPrincipal != 5);

		scanner.close();
	}
}
