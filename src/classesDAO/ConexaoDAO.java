
package classesDAO;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDAO {
    
    private String url = "jdbc:mysql://localhost:3306/nd_db";
    private String user = "root";
    private String password = "root";
    private Connection conn = null;
    private PreparedStatement ps;
    
    public Connection conectar(){
        try{
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url,user,password);
            
            System.out.println("Driver carregado corretamente.");
            System.out.println("\"Conexão com o banco de dados estabelecida.\"");
            return conn;
             
        }   catch (ClassNotFoundException e) {
            System.out.println("Driver não disponível para acesso.");
            return null;
            
        }   catch (SQLException e) {
            System.out.println("Fala ao estabelecer conexão com o banco de dados.");
            return null;
        }
    }
    
    public void desconectar(){
        try{
            conn.close();
            
        } catch(SQLException e){
            
        }
    }
}
