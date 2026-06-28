package dados;

import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
    private int numero;
    private String nome;
    private String email;
    private List<FormaPagamento> formasPagamento;
    private Contrato contrato;

    public Cliente(int numero, String nome, String email) {
        this.numero = numero;
        this.nome = nome;
        this.email = email;
        this.formasPagamento = new ArrayList<>();
        this.contrato = null;
    }

    public List<FormaPagamento> getFormasPagamento() {
        return this.formasPagamento;
    }

    public void adicionarFormaPagamento(FormaPagamento formaPagamento) {
        if (formaPagamento != null) {
            this.formasPagamento.add(formaPagamento);
        }
    }

    public void removerFormaPagamento(FormaPagamento formaPagamento) {
        this.formasPagamento.remove(formaPagamento);
    }

    public Contrato getContrato() {
        return this.contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public int getNumero() {
        return this.numero;
    }

    public String getNome() {
        return this.nome;
    }

    public String getEmail() {
        return this.email;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public abstract String descrever();

}
