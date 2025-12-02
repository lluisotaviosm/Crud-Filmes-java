package service;
import model.Filme;
import repository.FilmeRepository;
import java.util.List;
import java.util.Optional;

public class FilmeService {

    private final FilmeRepository repository;

    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }

    public Filme criarFilme(String titulo, String genero, int ano) {
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("Título é obrigatório.");
        if (genero == null || genero.trim().isEmpty())
            throw new IllegalArgumentException("Gênero é obrigatório.");
        if (ano < 1888)
            throw new IllegalArgumentException("Ano inválido.");

        return repository.salvar(titulo.trim(), genero.trim(), ano);
    }

    public List<Filme> listarFilmes() {
        return repository.listarTodos();
    }

    public boolean atualizarFilme(int id, String novoTitulo, String novoGenero, int novoAno) {
        if (novoTitulo == null || novoTitulo.trim().isEmpty())
            throw new IllegalArgumentException("Título é obrigatório.");
        if (novoGenero == null || novoGenero.trim().isEmpty())
            throw new IllegalArgumentException("Gênero é obrigatório.");
        if (novoAno < 1888)
            throw new IllegalArgumentException("Ano inválido.");

        return repository.atualizar(id, novoTitulo.trim(), novoGenero.trim(), novoAno);
    }

    public boolean deletarFilme(int id) {
        return repository.deletar(id);
    }

    public Optional<Filme> buscarPorId(int id) {
        return repository.buscarPorId(id);
    }
}