package app;

import dao.ClienteDAO;
import model.Cliente;

import java.util.Scanner;

public class InserirClientePreparado {

    /** Todos os dados são recebidos como parâmetro. */
    public static void inserir(String cpf, String nome, String email, int idade) {
        try {
            new ClienteDAO().inserir(new Cliente(cpf, nome, email, idade));
            System.out.println("Cliente inserido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao inserir cliente.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("CPF (11 dígitos): ");
        String cpf = sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Idade: ");
        int idade = Integer.parseInt(sc.nextLine());

        inserir(cpf, nome, email, idade);
    }
}
