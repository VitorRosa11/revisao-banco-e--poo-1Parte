
package DTO;

import DAO.ConexaoDAO;
import java.sql.Connection;

public class TesteConexao {
    
    public static void main(String[] args) {
        ConexaoDAO conexaoDAO = new ConexaoDAO();
        Connection conn = conexaoDAO.conectaBD();

        if (conn != null) {
            System.out.println("Teste de conexão: OK");
        } else {
            System.out.println("Teste de conex?o: FALHOU ?");
        }
    }
}
