
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class FabricaConexao {
   
    
    public static Connection getConexao() throws ClassNotFoundException, SQLException {

        Class.forName("org.postgresql.Driver");
        String URL = "jdbc:postgresql://localhost:5432/aula_poo";
        String USER = "postgres";
        String PASSWORD = "123";
        // Estabelecendo a conexão
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
