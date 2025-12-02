package model;

public class Filme {
    private final int id;
    private String titulo;
    private String genero;
    private int ano;

    public Filme(int id, String titulo, String genero, int ano) {
        this.id = id;           // atribui o id
        this.titulo = titulo;   // atribui o título
        this.genero = genero;   // atribui o gênero
        this.ano = ano;         // atribui o ano
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
    @Override
    public String toString() {
        return "Filme{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", ano=" + ano +
                '}';
    }
}

