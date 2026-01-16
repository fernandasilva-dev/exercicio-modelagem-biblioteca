import java.util.List;

public class Livro {

    private String isbn;
    private String titulo;
    private List<Autor> autores;
    private Editora editora;

    public Livro(String isbn, String titulo, List<Autor> autores, Editora editora) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autores = autores;
        this.editora = editora;
    }
}