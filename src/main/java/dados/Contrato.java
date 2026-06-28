package dados;

import java.time.LocalDate;

import catalogos.BancoContratos;

public class Contrato {
    private int id;
    private LocalDate data;
    private int periodo;
    private Cliente cliente;
    private Jogo jogo;
    private FormaPagamento formaPagamento;

    public Contrato(int id, LocalDate data, int periodo, Cliente cliente, Jogo jogo, FormaPagamento formaPagamento) {
        this.id = id;
        this.data = data;
        this.periodo = periodo;
        this.cliente = cliente;
        this.jogo = jogo;
        this.formaPagamento = formaPagamento;
    }

    public double calculcaValorFinal(BancoContratos bancoContratos) {
        double valorFinal = this.jogo.getValorDiario();

        if (this.jogo.getCategoria() == Categoria.AVENTURA) {
            valorFinal += this.jogo.getValorDiario() * 0.05;
        } else if (this.jogo.getCategoria() == Categoria.ESTRATEGIA) {
            valorFinal += this.jogo.getValorDiario() * 0.10;
        } else if (this.jogo.getCategoria() == Categoria.CORRIDA) {
            valorFinal += this.jogo.getValorDiario() * 0.15;
        }

        if (this.formaPagamento instanceof CartaoCredito) {
            valorFinal += this.jogo.getValorDiario() * 0.05;
        } else if (this.formaPagamento instanceof Pix) {
            valorFinal -= this.jogo.getValorDiario() * 0.05;
        }

        // Contagem de contratos do cliente
        int quantidadeDeTodosOsContratos = 0;

        // varre a lista com todos os contratos cadastrados, vendo se possui mais de um
        // contrato por cliente
        for (Contrato contrato : bancoContratos.getContratos()) {
            if (contrato.getCliente().getNumero() == this.cliente.getNumero()) {
                quantidadeDeTodosOsContratos++;
            }
        }

        if (quantidadeDeTodosOsContratos > 2) {
            valorFinal -= valorFinal * 0.03;
        }

        return valorFinal;
    }

    public int getId() {
        return this.id;
    }

    public LocalDate getData() {
        return this.data;
    }

    public int getPeriodo() {
        return this.periodo;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public Jogo getJogo() {
        return this.jogo;
    }

    public FormaPagamento getFormaPagamento() {
        return this.formaPagamento;
    }
}
