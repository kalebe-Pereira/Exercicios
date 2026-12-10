package Atividadade1;

public class CursoPresencial extends Curso{

    int sala;

    public CursoPresencial(String nome, int codigo, int cargaHoraria,  int sala)
    {
        super(nome, codigo, cargaHoraria);
        this.sala = sala;
    }
    
    @Override
    public void detalharCurso()
    {
        System.out.println("Aula presencial de " + nome + " na sala " + sala);
    }
    
}
