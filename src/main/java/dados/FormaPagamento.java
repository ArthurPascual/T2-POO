package dados;

import java.time.LocalDate;

public class FormaPagamento {
    private int cod;
    private int diaVencimento;

    public FormaPagamento(int cod, int diaVencimento) {
        this.cod = cod;
        this.diaVencimento = diaVencimento;
    }

    public int getCod() {
        return this.cod;
    }

    public int getDiaVencimento() {
        return this.diaVencimento;
    }
}
