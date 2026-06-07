
package classes;

import javax.swing.JOptionPane;

public class Login {
    String nome;
    String senha;
    
    
    public boolean logar(String nome, String senha){
        if (!nome.equals("123")  || !senha.equals("123") ){
            JOptionPane.showMessageDialog(null, "Login ou senha incorretos!");
            return false;
        } else {
            return true;
        }
    }
}
