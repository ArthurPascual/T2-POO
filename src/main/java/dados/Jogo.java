package dados;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Jogo {
    private int codigo;
    private String nome;
    private int ano;
    private double valorDiario;
    private Categoria categoria;
    private List<Contrato> contratos;

    public Jogo(int codigo, String nome, int ano, double valorDiario, Categoria categoria) {
        this.codigo = codigo;
        this.nome = nome;
        this.ano = ano;
        this.valorDiario = valorDiario;
        this.categoria = categoria;
        this.contratos = new ArrayList<Contrato>();
    }

    public int getCodigo() {
        return this.codigo;
    }

    public String getNome() {
        return this.nome;
    }

    public int getAno() {
        return this.ano;
    }

    public double getValorDiario() {
        return this.valorDiario;
    }

    public Categoria getCategoria() {
        return this.categoria;
    }

    public List<Contrato> getContratos() {
        List<Contrato> contratosAux = new ArrayList<>(this.contratos);
        return contratosAux;
    }

    public void addContrato(Contrato contrato) {
        this.contratos.add(contrato);
    }

    public boolean estaContratado() {
        for (Contrato contrato : this.contratos) {
            if (contrato.getData().plusDays(contrato.getPeriodo()).isAfter(LocalDate.now())) {
                return true;
            }
        }

        return false;
    }
}
