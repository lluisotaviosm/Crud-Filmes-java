package app;

import model.Filme;
import repository.FilmeRepository;
import service.FilmeService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        // Cria instâncias das camadas
        FilmeRepository repository = new FilmeRepository();
        FilmeService service = new FilmeService(repository);
        Scanner scanner = new Scanner(System.in);

        boolean rodando = true;

        while (rodando) {
            System.out.println("\n=== GERENCIADOR DE FILMES ===");
            System.out.println("1. Cadastrar filme");
            System.out.println("2. Listar filmes");
            System.out.println("3. Atualizar filme");
            System.out.println("4. Excluir filme");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");

            String op = scanner.nextLine().trim();

            switch (op) {
                case "1":
                    try {
                        System.out.print("Título: ");
                        String titulo = scanner.nextLine();

                        System.out.print("Gênero: ");
                        String genero = scanner.nextLine();

                        System.out.print("Ano: ");
                        int ano = Integer.parseInt(scanner.nextLine().trim());

                        Filme f = service.criarFilme(titulo, genero, ano);
                        System.out.println("Filme criado: " + f);

                    } catch (NumberFormatException e) {
                        System.out.println("Ano inválido.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case "2":
                    List<Filme> filmes = service.listarFilmes();
                    if (filmes.isEmpty()) {
                        System.out.println("Nenhum filme encontrado.");
                    } else {
                        filmes.forEach(System.out::println);
                    }
                    break;

                case "3":
                    try {
                        System.out.print("ID do filme: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Optional<Filme> opt = service.buscarPorId(id);

                        if (opt.isEmpty()) {
                            System.out.println("Filme não encontrado.");
                            break;
                        }

                        System.out.print("Novo título: ");
                        String nt = scanner.nextLine();

                        System.out.print("Novo gênero: ");
                        String ng = scanner.nextLine();

                        System.out.print("Novo ano: ");
                        int na = Integer.parseInt(scanner.nextLine().trim());

                        boolean ok = service.atualizarFilme(id, nt, ng, na);

                        System.out.println(ok ? "Atualizado!" : "Falha ao atualizar.");

                    } catch (NumberFormatException e) {
                        System.out.println("Ano ou ID inválido.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case "4":
                    try {
                        System.out.print("ID do filme: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        boolean deletado = service.deletarFilme(id);

                        System.out.println(deletado ? "Deletado!" : "Não encontrado.");

                    } catch (NumberFormatException e) {
                        System.out.println("ID inválido.");
                    }
                    break;

                case "5":
                    rodando = false;
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}

