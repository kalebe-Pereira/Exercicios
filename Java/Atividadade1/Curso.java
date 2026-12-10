package Atividadade1;

public  class Curso{
    String nome;
    int codigo;
    int cargaHoraria;

    public Curso(String nome, int codigo, int cargaHoraria)
    {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public  void detalharCurso()
    {
        System.out.println("Curso de " + nome);
    }
}