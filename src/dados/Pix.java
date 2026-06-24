package dados;

public class Pix extends FormaPagamento{
    private String chave;

    public Pix(int cod, int diaVencimento, String chave) {
        super(cod, diaVencimento);
        this.chave = getChave();
    }

    public String getChave() { return this.chave; }
}
