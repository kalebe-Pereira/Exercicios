package Atividadade1;

public class Avaliacao {
    private double nota;
    private String decricao;


    public void atribuirNota(double valor)
    {
        if(valor >= 0 && valor <=10)
        {
            this.nota = valor;
        }
    }

    public double getNota()
    {
        return nota;
    }

    public void atribuirDescricao(String decricao)
    {
        this.decricao = decricao;
    }

    public String getDescricao()
    {
        return decricao;
    }
}
