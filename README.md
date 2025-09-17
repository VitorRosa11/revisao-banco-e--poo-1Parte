# Projeto Banco - Revisão POO II

Este projeto foi desenvolvido como atividade da disciplina **Programação Orientada a Objetos II (POO II)**.  
O objetivo principal é realizar a conexão de uma aplicação Java com um banco de dados relacional, implementar a tela de login e estruturar o código de forma organizada em camadas.

---

## 🚀 Tecnologias Utilizadas
- **Java**
- **NetBeans IDE**
- **MySQL** (SGDB)
- **MySQL Connector/J** (driver JDBC para conexão do Java com MySQL)

---

## 📂 Estrutura do Projeto
O projeto está dividido em camadas para melhor organização:

- `DTO` → Classes de transferência de dados.
- `DAO` → Classes de acesso ao banco de dados.
- `VIEW` → Interface gráfica construída no NetBeans (`TelaLogin`).
- `CONEXÃO` → Classe responsável pela conexão com o banco de dados (`ConexaoDAO`).

---

## ⚙️ Conexão com o Banco de Dados
A classe `ConexaoDAO` realiza a conexão com o MySQL através do JDBC:

```java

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

