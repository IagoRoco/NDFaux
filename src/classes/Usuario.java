
package classes;

// Representa os usuários do software
public class Usuario {
    private String login;
    private String senha;
    private boolean administrador;

    public boolean isAdministrador() {
        return administrador;
    }

    public void setAdministrador(boolean administrador) {
        this.administrador = administrador;
    }
    //Construtor vazio
    public Usuario () {
        
    }
    
    //Pegar e alterar
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
    
}
