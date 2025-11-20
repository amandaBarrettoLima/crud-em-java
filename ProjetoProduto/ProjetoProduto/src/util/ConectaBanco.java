package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectaBanco {
    
        public static Connection getConexao() throws ClassNotFoundException, SQLException {

        String DRIVER = "com.mysql.cj.jdbc.Driver";
        String URL = "jdbc:mysql://localhost:3306/projeto_produto"; 
        String USERNAME = "root"; 
        String PASSWORD = ""; 
        

        Class.forName(DRIVER);

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
    
}