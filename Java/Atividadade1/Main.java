package Atividadade1;

public class Main {
    public static void main(String[] args) {
        
        Aluno aluno = new Aluno("Kleber", 179, "ADS");
        aluno.atribuirNota(7.12);
        aluno.atribuirDescricao("Aluno passou de ano.");

        Professor professor = new Professor("Edmar", "Poo", 12);
        professor.atribuirNota(7);
        professor.atribuirDescricao("Nota mínima para aprovação");

        Curso cursoEAD = new CursoEAD("Análise e Desenvolvimento de Sistemas", 1111, 1024, "Classroom");
        cursoEAD.detalharCurso();

        Curso cursoPresencial = new CursoPresencial("Ciências da Computação", 2222, 4020, 3);
        cursoPresencial.detalharCurso();

        Turma turma = new Turma(987, professor, cursoPresencial);
        turma.adicionarAluno(aluno);

        turma.exibirTurma();
    }
}
