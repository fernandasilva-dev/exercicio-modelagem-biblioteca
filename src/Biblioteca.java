import java.util.List;

public class Biblioteca {

    private String nome;
    private List<Exemplar> exemplares;

    public Biblioteca(String nome, List<Exemplar> exemplares) {
        this.nome = nome;
        this.exemplares = exemplares;
    }
}