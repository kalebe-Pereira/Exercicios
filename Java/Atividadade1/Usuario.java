package Atividadade1;

public class Usuario implements Autenticacao {

    String senha;
    String login;

    public Usuario(String login, String senha)
    {
        this.login = login;
        this.senha = senha;
    }
    @Override
    public void autenticar(String login, String senha)
    {
        if(login == this.login && senha == this.senha)
        {
            System.out.println("Login Realizado. Bem vindo!");
        }
        else
        {
            System.out.println("Erro! Login ou senha inválido!");
        }
    }
    
}
