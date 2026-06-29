package dados;

import java.time.LocalDate;

public class FormaPagamento {
    private int cod;
    private LocalDate diaVencimento;

    public FormaPagamento(int cod, LocalDate diaVencimento) {
        this.cod = cod;
        this.diaVencimento = diaVencimento;
    }

    public int getCod() {
        return this.cod;
    }

    public LocalDate getDiaVencimento() {
        return this.diaVencimento;
    }
}
