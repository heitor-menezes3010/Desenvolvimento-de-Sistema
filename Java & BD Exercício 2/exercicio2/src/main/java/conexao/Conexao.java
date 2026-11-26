package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String SERVER = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE = "escola";
    private static final String USER = "root";
    private static final String PASSWD = "";
    private static final String URL =
            "jdbc:mysql://" + SERVER + ":" + PORT + "/" + DATABASE;

    private Conexao() {
    }

    public static Connection getConexao() throws SQLException {
        try {
            // Carrega o Driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL não encontrado. Verifique o pom.xml.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWD);
    }
}
