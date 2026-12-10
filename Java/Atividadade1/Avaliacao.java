package Atividadade1;

public class Avaliacao {
    private float nota;
    private String decricao;


    public void atribuirNota(float valor)
    {
        if(valor >= 0 && valor <=10)
        {
            this.nota = valor;
        }
    }

    public float getNota()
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
