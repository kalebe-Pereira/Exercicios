package Atividadade1;

import java.util.ArrayList;

public class Turma {
    int codigo;
    Professor professor;
    Curso curso;
    ArrayList<Aluno> listaAlunos = new ArrayList<>();
    int quantidadeAlunos;

    public Turma(int codigo, Professor professor, Curso  curso)
    {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
    }
    
    public void adicionarAluno(Aluno aluno)
    {
        listaAlunos.add(aluno);
        quantidadeAlunos++;
    }

    public void removerAluno(Aluno aluno)
    {
        for (int i = 0; i < listaAlunos.size(); i++)
        {
            if(listaAlunos.get(i).nome.equals(aluno.nome))
            {
                listaAlunos.remove(aluno);
                quantidadeAlunos--;
                return;
            }
        }
    }

    public void exibirTurma()
    {
        System.out.println("======================================");
        System.out.println("                TURMA                 ");
        System.out.println("======================================");
        System.out.println("Código da turma: " + codigo);
        System.out.println("Curso: " + curso.nome);
        System.out.println("PRofessor: " + professor.nome);
        System.out.println("Quantidade de Alunos: " + quantidadeAlunos);
        System.out.println("======================================");
    }
}
