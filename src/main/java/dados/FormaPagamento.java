package dados;

public class FormaPagamento {
    private int cod;
    private int diaVencimento;
    private Cliente cliente;

    public FormaPagamento(int cod, int diaVencimento, Cliente cliente) {
        this.cod = cod;
        this.diaVencimento = diaVencimento;
        this.cliente = cliente;
    }

    public int getCod() {
        return this.cod;
    }

    public int getDiaVencimento() {
        return this.diaVencimento;
    }

    public Cliente getCliente() {
        return this.cliente;
    }
}
