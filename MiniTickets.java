package mini_tickets;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner; 

public class Main {

  
	static final String URL = "jdbc:mysql://localhost:3306/mini_sistema_tickets_db";
    static final String USER = "root";
    static final String PASSWORD = "";

    public static void main(String[] args) {
        
    
        Scanner teclado = new Scanner(System.in); 
        int opcao = 0;
        
        do { 
            System.out.println("\n--- MINI SISTEMA DE TICKETS (ASC) ---");
            System.out.println("1. Criar novo cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Atualizar cliente");
            System.out.println("4. Deletar cliente");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = teclado.nextInt();
            
        
            switch (opcao) {
                case 1:
                    criarCliente(teclado); 
                    break;
                case 2:
                    listarClientes(); 
                    break;
                case 3:
                    atualizarCliente(teclado);
                    break;
                case 4:
                    deletarCliente(teclado); 
                    break;
                case 5:
                    System.out.println("Saindo do sistema... Obrigado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (opcao != 5);
        
        teclado.close(); 
        
    } 
    
    

    public static void criarCliente(Scanner teclado) {
        System.out.print("Digite o nome do novo cliente: ");
        teclado.nextLine(); 
        String nome = teclado.nextLine(); 
        
        System.out.print("Digite o email do novo cliente: ");
        String email = teclado.nextLine(); // Lê o email
        
        String sql = "INSERT INTO clientes (nome, email) VALUES ('" + nome + "', '" + email + "')";
        
    
        try (Connection conexao = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conexao.createStatement()) {
            
            int linhasAfetadas = stmt.executeUpdate(sql);
            System.out.println("CLIENTE CRIADO! Linhas afetadas: " + linhasAfetadas);
            
        } catch (SQLException e) {
            System.out.println("FALHA AO CRIAR CLIENTE!");
            e.printStackTrace();
        }
    }
    
    
    public static void listarClientes() {
        String sql = "SELECT * FROM clientes";
        
        try (Connection conexao = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) { // O "R" precisa do ResultSet
            
            System.out.println("\n--- LISTA DE CLIENTES ---");
            while (rs.next()) {
                int id = rs.getInt("id_cliente");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                System.out.println("ID: " + id + ", Nome: " + nome + ", Email: " + email);
            }
            System.out.println("--- FIM DA LISTA ---");
            
        } catch (SQLException e) {
            System.out.println("FALHA AO LISTAR CLIENTES!");
            e.printStackTrace();
        }
    }
    
 
    public static void atualizarCliente(Scanner teclado) {
        System.out.print("Digite o ID do cliente que você quer ATUALIZAR: ");
        int id = teclado.nextInt();
        teclado.nextLine(); 
        
        System.out.print("Digite o novo email: ");
        String novoEmail = teclado.nextLine();
        
        String sql = "UPDATE clientes SET email = '" + novoEmail + "' WHERE id_cliente = " + id;
        
        try (Connection conexao = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conexao.createStatement()) {
            
            int linhasAfetadas = stmt.executeUpdate(sql);
            System.out.println("CLIENTE ATUALIZADO! Linhas afetadas: " + linhasAfetadas);
            
        } catch (SQLException e) {
            System.out.println("FALHA AO ATUALIZAR CLIENTE!");
            e.printStackTrace();
        }
    }
    
   
    public static void deletarCliente(Scanner teclado) {
        System.out.print("Digite o ID do cliente que você quer DELETAR: ");
        int id = teclado.nextInt();
        
        String sql = "DELETE FROM clientes WHERE id_cliente = " + id;
        
        try (Connection conexao = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conexao.createStatement()) {
            
            int linhasAfetadas = stmt.executeUpdate(sql);
            System.out.println("CLIENTE DELETADO! Linhas afetadas: " + linhasAfetadas);
            
        } catch (SQLException e) {
            System.out.println("FALHA AO DELETAR CLIENTE! (Talvez ele tenha tickets?)");
            e.printStackTrace();
        }
    }

} 