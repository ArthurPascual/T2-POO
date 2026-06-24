package dados;

import java.util.Date;

public class CartaoCredito extends FormaPagamento {
    private String numero;
    private Date validade;

    public CartaoCredito(int cod, int diaVencimento, String numero, Date validade) {
        super(cod, diaVencimento);
        this.numero = numero;
        this.validade = validade;
    }

    public String getNumero() { return this.numero; }
    public Date getValidade() { return this.validade; }
}
