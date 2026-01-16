import java.time.LocalDate;

public class Reserva {

    private LocalDate dataSolicitacao;
    private LocalDate dataExpiracao;
    private Usuario usuario;
    private Livro livro;

    public Reserva(Usuario usuario, Livro livro, LocalDate dataExpiracao) {
        this.usuario = usuario;
        this.livro = livro;
        this.dataSolicitacao = LocalDate.now();
        this.dataExpiracao = dataExpiracao;
    }
}