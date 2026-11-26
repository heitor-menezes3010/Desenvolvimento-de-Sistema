package app;

import dao.ClienteDAO;
import model.Cliente;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        ClienteDAO dao = new ClienteDAO();

        try {
            // Inserir
            Cliente c = new Cliente("Maria Silva", "maria@email.com", "11999999999");
            dao.inserir(c);
            System.out.println("Inserido: " + c);

            // Buscar por ID
            System.out.println("Busca por ID: " + dao.buscarPorId(c.getId()));

            // Atualizar
            c.setTelefone("11888888888");
            System.out.println("Atualizado? " + dao.atualizar(c));

            // Buscar por nome
            System.out.println("Busca por nome: " + dao.buscarPorNome("Maria"));

            // Listar todos
            dao.listarTodos().forEach(System.out::println);

            // Deletar
            System.out.println("Deletado? " + dao.deletar(c.getId()));

        } catch (SQLException e) {
            System.err.println("Erro no banco: " + e.getMessage());
        }
    }
}
