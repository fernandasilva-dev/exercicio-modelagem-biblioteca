public class Exemplar {

    private String codigo;
    private Livro livro;
    private Biblioteca biblioteca;

    public Exemplar(String codigo, Livro livro, Biblioteca biblioteca) {
        this.codigo = codigo;
        this.livro = livro;
        this.biblioteca = biblioteca;
    }
}