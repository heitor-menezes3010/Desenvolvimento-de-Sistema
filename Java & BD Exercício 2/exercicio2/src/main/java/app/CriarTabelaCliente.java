package app;

import dao.ClienteDAO;

public class CriarTabelaCliente {
    public static void main(String[] args) {
        try {
            new ClienteDAO().criarTabela();
            System.out.println("Tabela cliente criada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao criar a tabela.");
            e.printStackTrace();
        }
    }
}
