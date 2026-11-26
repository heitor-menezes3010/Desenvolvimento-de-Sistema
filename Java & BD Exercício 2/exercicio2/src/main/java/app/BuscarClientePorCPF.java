package app;

import dao.ClienteDAO;
import model.Cliente;

public class BuscarClientePorCPF {
    public static void main(String[] args) {
        String cpf = "12345678901"; // CPF a ser buscado
        try {
            Cliente c = new ClienteDAO().buscarPorCpf(cpf);
            if (c == null) {
                System.out.println("Cliente não encontrado para o CPF " + cpf);
            } else {
                System.out.println(c);
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar cliente.");
            e.printStackTrace();
        }
    }
}
