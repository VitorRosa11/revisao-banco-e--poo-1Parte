
package DAO;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDAO {

    public Connection conectaBD() {
        Connection conn = null;

        try {
            String url = "jdbc:mysql://localhost:3306/db_login";
            String user = "root";       
            String password = "rootVitor2009";    

            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexão com o banco realizada com sucesso!");
            
        } catch (SQLException erro) {
            System.out.println("Erro na conexão: " + erro.getMessage());
        }

        return conn;
    }

    
    }

