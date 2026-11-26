package app;

import dao.ClienteDAO;
import model.Cliente;

public class InserirCliente {
    public static void main(String[] args) {
        // Valores fixos no código
        Cliente cliente = new Cliente("12345678901", "João da Silva", "joao@email.com", 30);
        try {
            System.out.println("Conectando ao Banco de Dados...");
            new ClienteDAO().inserir(cliente);
            System.out.println("Cliente inserido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao inserir cliente.");
            e.printStackTrace();
        }
    }
}
