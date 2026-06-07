
package classesDAO;

import classes.Defeito;
import classes.Mensagem;
import java.sql.Connection;
import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException; 
import java.sql.PreparedStatement;

public class MensagemDAO {
    
    private Connection conn;
    
    public MensagemDAO(Connection conn){
        this.conn = conn;
    }
    
    public List<Mensagem> listarMensagensTitulo(int idDefeito) {
        List<Mensagem> ld = new ArrayList<>();
        String sql = "SELECT idMensagem, titulo, texto FROM mensagem WHERE idDefeito = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idDefeito);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Mensagem m = new Mensagem();
                m.setIdMensagem(rs.getInt("idMensagem"));
                m.setTitulo(rs.getString("titulo"));
                m.setTexto(rs.getString("texto"));
                ld.add(m);
            }

        } catch (SQLException e) {
            System.out.println("Falha ao acessar tabela mensagem: " + e.getMessage());
        }

        return ld;
} 
    public void adicionarMensagem(Mensagem mensagem) {
    String sql = "INSERT INTO mensagem (titulo, texto, idDefeito) VALUES (?, ?, ?)";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, mensagem.getTitulo());
        stmt.setString(2, mensagem.getTexto());
        stmt.setInt(3, mensagem.getDefeito().getIdDefeito());

        stmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
        throw new RuntimeException("Erro ao inserir mensagem: " + e.getMessage());
    }
  } 
    public void deletarMensagem(Mensagem mensagem) {
    String sql = "DELETE FROM mensagem WHERE idMensagem = ?";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, mensagem.getIdMensagem());
        stmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
        throw new RuntimeException("Erro ao deletar mensagem: " + e.getMessage());
    }
  }  
} 
