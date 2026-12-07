package Atividadade1;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Kleber";
        aluno.curso = "ADS";
        aluno.matricula = 1234;

        Professor professor = new Professor();
        professor.nome = "Edmar";
        professor.especialidade = "POO";
    
        Curso curso = new Curso();
        curso.nome = "Análise e Desenvolvimento de Sistemas";
        curso.codigo = 220;
        curso.cargaHoraria = 1024;

        Turma turma = new Turma();

        turma.curso = curso;
        turma.professor = professor;
        turma.codigo = 9999999;
        turma.adicionarAluno(aluno);
        turma.exibirTurma();
        
    }
}
