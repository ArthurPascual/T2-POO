package dados;

import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
    private int numero;
    private String nome;
    private String email;
    private List<FormaPagamento> formasPagamento;
    private List<Contrato> contratos;

    public Cliente(int numero, String nome, String email) {
        this.numero = numero;
        this.nome = nome;
        this.email = email;
        this.formasPagamento = new ArrayList<>();
        this.contratos = new ArrayList<>();
    }

    public List<FormaPagamento> getFormasPagamento() {
        List<FormaPagamento> formasPagamentoAux = new ArrayList<>(this.formasPagamento);
        return formasPagamentoAux;
    }

    public boolean addFormaPagamento(FormaPagamento formaPagamento) {
        if (formaPagamento == null) {
            return false;
        }

        for (FormaPagamento formaPagamentoAux : this.formasPagamento) {
            if (formaPagamentoAux.getCod() == formaPagamento.getCod()) {
                return false;
            }
        }

        this.formasPagamento.add(formaPagamento);
        return true;
    }

    public List<Contrato> getContratos() {
        return new ArrayList<>(this.contratos);
    }

    public boolean addContrato(Contrato contrato) {
        if (contrato == null) {
            return false;
        }

        for (Contrato contratoAtual : this.contratos) {
            if (contratoAtual.getId() == contrato.getId()) {
                return false;
            }
        }

        this.contratos.add(contrato);

        return true;
    }

    public double getMontanteContratos() {
        double montante = 0.0;
        for (Contrato contrato : this.contratos) {
            montante += contrato.calculaValorFinal();
        }
        return montante;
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

    public abstract String getDocumento();
}
