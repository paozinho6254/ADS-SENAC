package EAD.estruturaDados.gerenciadorNotas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de notas a serem inseridas: ");
        int quantidade = Integer.parseInt(scanner.nextLine().trim());

        if (quantidade <= 0) {
            System.out.println("A quantidade de notas deve ser maior que zero.");
            scanner.close();
            return;
        }

        Turma turma = new Turma();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Digite a nota (0 a 10) do aluno " + (i) + ": ");
            boolean notaValida = false;
            String entrada;
            double nota = 0;
            while (notaValida == false) {
                entrada = scanner.nextLine().trim().replace(",", ".");
                nota = Double.parseDouble(entrada);
                if (nota < 0 || nota > 10) {
                    System.out.println("Nota invalida! Digite um valor entre 0 e 10.");
                } else {
                    notaValida = true;
                }
            }
            turma.addAluno(i, nota);
        }

        OrdenadorSelecao ordenador = new OrdenadorSelecao();
        ordenador.ordenarCrescente(turma.getAlunos());

        System.out.println("\nLista de Notas Ordenadas (Crescente)");
        turma.exibirNotas();

        scanner.close();
    }
}