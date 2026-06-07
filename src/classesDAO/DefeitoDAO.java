
package classesDAO;

import classes.Defeito;
import java.sql.Connection;
import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException; 
import java.sql.PreparedStatement;
        
public class DefeitoDAO {
    
    private Connection conn;
    
    public DefeitoDAO(Connection conn){
        this.conn = conn;
    }
    
    public List<Defeito> listarDefeitos() {
        List<Defeito> ld = new ArrayList<>();
        String sql = "SELECT idDefeito, nome FROM defeito";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Defeito d = new Defeito();
                d.setIdDefeito(rs.getInt("idDefeito"));
                d.setNome(rs.getString("nome"));   
                ld.add(d);
            }
            
        } catch (SQLException e) {
                System.out.println("Falha ao acessar tabela defeitos");
                }
        
        return ld;
    } 
    
}
