package repository;
import model.Filme;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilmeRepository {

    private final List<Filme> filmes = new ArrayList<>();
    private int proxId = 1;

    // Cria e salva um novo filme
    public Filme salvar(String titulo, String genero, int ano) {
        Filme f = new Filme(proxId++, titulo, genero, ano);
        filmes.add(f);
        return f;
    }
    public List<Filme> listarTodos() {
        return new ArrayList<>(filmes);
    }
    public Optional<Filme> buscarPorId(int id) {
        return filmes.stream()
                .filter(f -> f.getId() == id)
                .findFirst();
    }
    public boolean atualizar(int id, String novoTitulo, String novoGenero, int novoAno) {
        Optional<Filme> opt = buscarPorId(id);
        if (opt.isPresent()) {
            Filme f = opt.get();
            f.setTitulo(novoTitulo);
            f.setGenero(novoGenero);
            f.setAno(novoAno);
            return true;
        }
        return false;
    }
    public boolean deletar(int id) {
        return filmes.removeIf(f -> f.getId() == id);
    }
}