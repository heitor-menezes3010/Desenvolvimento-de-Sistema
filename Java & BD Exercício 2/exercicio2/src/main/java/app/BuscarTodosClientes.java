package app;

import dao.ClienteDAO;
import model.Cliente;

import java.util.List;

public class BuscarTodosClientes {
    public static void main(String[] args) {
        try {
            List<Cliente> clientes = new ClienteDAO().buscarTodos();
            if (clientes.isEmpty()) {
                System.out.println("Nenhum cliente cadastrado.");
            }
            for (Cliente c : clientes) {
                System.out.println("ID: " + c.getId());
                System.out.println("CPF: " + c.getCpf());
                System.out.println("Nome: " + c.getNome());
                System.out.println("Email: " + c.getEmail());
                System.out.println("Idade: " + c.getIdade());
                System.out.println("----------------------");
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar clientes.");
            e.printStackTrace();
        }
    }
}
