package Atividadade1;

public class CursoEAD extends Curso{
    
    String plataforma;

    public CursoEAD(String nome, int codigo, int cargaHoraria, String plataforma) {
        super(nome, codigo, cargaHoraria);
        this.plataforma = plataforma;
    }
    
    @Override
    public void detalharCurso()
    {
        System.out.println("Aula digital de " + nome + " na plataforma " + plataforma);
    }
}
