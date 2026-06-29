package dados;

public class Pix extends FormaPagamento {
    private String chave;

    public Pix(int cod, int diaVencimento, Cliente cliente, String chave) {
        super(cod, diaVencimento, cliente);
        this.chave = chave;
    }

    public String getChave() {
        return this.chave;
    }
}
