package EAD.estruturaDados.gerenciadorNotas;

public class Aluno {
    
    private int id;
    private double nota;

    public Aluno(int id, double nota) {
        this.id = id;
        this.nota = nota;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Aluno [id=" + id + ", nota=" + nota + "]";
    }

}
