package dados;

import java.util.Date;

public class Contrato {
    private int id;
    private Date data;
    private int periodo;
    private Cliente cliente;
    private Jogo jogo;
    private FormaPagamento formaPagamento;

    public Contrato(int id, Date data, int periodo, Cliente cliente, Jogo jogo, FormaPagamento formaPagamento) {
        this.id = id;
        this.data = data;
        this.periodo = periodo;
        this.cliente = cliente;
        this.jogo = jogo;
        this.formaPagamento = formaPagamento;
    }

    public double calculcaValorFinal(){
        return 0.0;
    }

    public int getId() { return this.id; }
    public Date getData() { return this.data; }
    public int getPeriodo() { return this.periodo; }
    public Cliente getCliente() { return this.cliente; }
    public Jogo getJogo() { return this.jogo; }
    public FormaPagamento getFormaPagamento() { return this.formaPagamento; }
}
