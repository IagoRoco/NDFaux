
package classes;

// Representa os defeitos nos aparelhos
public class Defeito { 
    private int idDefeito;
    private String nome;
    
    //Construtor vazio
    public Defeito(){
        
    }
    
    public String toString() {
        return nome;
    }
    
    //Pegar e alterar

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public int getIdDefeito() {
        return idDefeito;
    }

    public void setIdDefeito(int idDefeito) {
        this.idDefeito = idDefeito;
    }
}
