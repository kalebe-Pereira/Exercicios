package Atividadade1;

public class Professor extends Avaliacao{

    String nome;
    String especialidade;
    int registro;

    public Professor(String nome, String especialidade, int registro)
    {
        this.nome = nome;
        this.especialidade = especialidade;
        this.registro = registro;
    }
}