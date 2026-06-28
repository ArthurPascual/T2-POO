package dados;

import java.time.LocalDate;

public class Pix extends FormaPagamento {
    private String chave;

    public Pix(int cod, LocalDate diaVencimento, String chave) {
        super(cod, diaVencimento);
        this.chave = chave;
    }

    public String getChave() {
        return this.chave;
    }
}
