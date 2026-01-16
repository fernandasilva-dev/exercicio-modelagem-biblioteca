import java.time.LocalDate;

public class Emprestimo {

    private LocalDate dataRetirada;
    private LocalDate dataDevolucao;
    private Usuario usuario;
    private Exemplar exemplar;

    public Emprestimo(Usuario usuario, Exemplar exemplar) {
        this.usuario = usuario;
        this.exemplar = exemplar;
        this.dataRetirada = LocalDate.now();
    }

    public void devolver() {
        this.dataDevolucao = LocalDate.now();
    }
}