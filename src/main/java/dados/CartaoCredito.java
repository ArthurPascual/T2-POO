package dados;

import java.time.LocalDate;

public class CartaoCredito extends FormaPagamento {
    private String numero;
    private LocalDate validade;

    public CartaoCredito(int cod, LocalDate diaVencimento, String numero, LocalDate validade) {
        super(cod, diaVencimento);
        this.numero = numero;
        this.validade = validade;
    }

    public String getNumero() {
        return this.numero;
    }

    public LocalDate getValidade() {
        return this.validade;
    }
}
