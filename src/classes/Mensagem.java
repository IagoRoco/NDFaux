
package classes;

// Representa as mensagens que serão enviados aos clientes
public class Mensagem {
    private Defeito defeito;
    private int IdMensagem;
    private String titulo;
    private String texto;
    
    //Construtor vazio
    public Mensagem (){
        
    }
    public String toString() {
        return titulo;
    }
    
    //Pegar e alterar
    public Defeito getDefeito() {
        return defeito;
    }

    public void setDefeito(Defeito defeito) {
        this.defeito = defeito;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public int getIdMensagem() {
        return IdMensagem;
    }

    public void setIdMensagem(int IdMensagem) {
        this.IdMensagem = IdMensagem;
    }
    
    
    
}
