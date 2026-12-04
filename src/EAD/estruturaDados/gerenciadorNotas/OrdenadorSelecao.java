package EAD.estruturaDados.gerenciadorNotas;

import java.util.List;

public class OrdenadorSelecao {

    public void ordenarCrescente(List<Aluno> alunos) {
        int tamanho = alunos.size();

        for (int i = 0; i < tamanho - 1; i++) {
            int indiceMenor = i;

            for (int j = i + 1; j < tamanho; j++) {
                if (alunos.get(j).getNota() < alunos.get(indiceMenor).getNota()) {
                    indiceMenor = j;
                }
            }

            if (indiceMenor != i) {
                Aluno temporario = alunos.get(i);
                alunos.set(i, alunos.get(indiceMenor));
                alunos.set(indiceMenor, temporario);
            }
        }
    }
}