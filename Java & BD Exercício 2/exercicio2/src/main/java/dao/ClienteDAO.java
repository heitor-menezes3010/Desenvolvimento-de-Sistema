package dao;

import conexao.Conexao;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    /** Cria a tabela cliente via JDBC (se ainda não existir). */
    public void criarTabela() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS cliente ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "cpf VARCHAR(11) NOT NULL UNIQUE, "
                + "nome VARCHAR(255) NOT NULL, "
                + "email VARCHAR(255) NOT NULL, "
                + "idade INT NOT NULL)";
        try (Connection conn = Conexao.getConexao();
             Statement st = conn.createStatement()) {
            st.execute(sql);
        }
    }

    public void inserir(Cliente c) throws SQLException {
        String sql = "INSERT INTO cliente (cpf, nome, email, idade) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getCpf());
            stmt.setString(2, c.getNome());
            stmt.setString(3, c.getEmail());
            stmt.setInt(4, c.getIdade());
            stmt.executeUpdate();
        }
    }

    public List<Cliente> buscarTodos() throws SQLException {
        String sql = "SELECT id, cpf, nome, email, idade FROM cliente";
        List<Cliente> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    /** Retorna o cliente ou null se o CPF não existir. */
    public Cliente buscarPorCpf(String cpf) throws SQLException {
        String sql = "SELECT id, cpf, nome, email, idade FROM cliente WHERE cpf = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        }
        return null;
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getInt("id"),
                rs.getString("cpf"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getInt("idade"));
    }
}
