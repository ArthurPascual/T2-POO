package dados;

import java.time.LocalDate;

public class CartaoCredito extends FormaPagamento {
    private String numero;
    private LocalDate validade;

    public CartaoCredito(int cod, int diaVencimento, Cliente cliente, String numero, LocalDate validade) {
        super(cod, diaVencimento, cliente);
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
