
package classesDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;        
import classes.Usuario;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class UsuarioDAO {

    public static Usuario validarLogin(Usuario usuario){
        String sql ="SELECT * FROM usuario WHERE login = ? AND senha = MD5(?)";
        Usuario usuarioEncontrado = null;   
        
        try {
            ConexaoDAO cd = new ConexaoDAO();
            Connection conn = cd.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, usuario.getLogin());
            ps.setString(2, usuario.getSenha());
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                usuarioEncontrado = new Usuario();
                usuarioEncontrado.setLogin(rs.getString("login"));
                usuarioEncontrado.setSenha(rs.getString("senha"));
                usuarioEncontrado.setAdministrador(rs.getBoolean("administrador"));
                
            }
            
            rs.close();
            ps.close();
            conn.close();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao validar login: \n"+ e.getMessage());
        }
        return usuarioEncontrado;
    }
    
    public void adicionarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (login, senha, administrador) VALUES (?, MD5(?), ?)";

        try {
            ConexaoDAO cd = new ConexaoDAO();
            Connection conn = cd.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, usuario.getLogin());
            ps.setString(2, usuario.getSenha());
            ps.setBoolean(3, usuario.isAdministrador());

            ps.executeUpdate();

            ps.close();
            conn.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao criar usuário: \n" + e.getMessage());
        }
      }
    
    public void deletarUsuarioPorNome(String login) {
        String sql = "DELETE FROM usuario WHERE login = ?";

        try {
            ConexaoDAO cd = new ConexaoDAO();
            Connection conn = cd.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, login);
            int linhasAfetadas = ps.executeUpdate();

            ps.close();
            conn.close();

            if (linhasAfetadas > 0) {
                JOptionPane.showMessageDialog(null, "Usuário '" + login + "' excluído com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "Usuário '" + login + "' não encontrado.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir usuário: \n" + e.getMessage());
        }
    }
}