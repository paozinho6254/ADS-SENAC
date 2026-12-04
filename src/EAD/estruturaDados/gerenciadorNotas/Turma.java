package EAD.estruturaDados.gerenciadorNotas;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private List<Aluno> alunos;

    public Turma() {
        this.alunos = new ArrayList<>();
    }

    public Turma(List<Aluno> alunos) {
        this.alunos = alunos;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void addAluno(int id, double nota) {
        this.alunos.add(new Aluno(id, nota));
    }

    public void exibirNotas() {
        for (Aluno aluno : alunos) {
            System.out.printf("Aluno %d: %.2f%n", aluno.getId(), aluno.getNota());
        }
    }
}