package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class FabricaConexao {
    
       
    public static Connection getConexao() throws ClassNotFoundException, SQLException {
        
        Class.forName("org.postgres.Driver");
        String URL = "jdbc:postgres://localhost:5432/cloudpages";
        String USER = "postgres";
        String PASSWORD = "";
        
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
