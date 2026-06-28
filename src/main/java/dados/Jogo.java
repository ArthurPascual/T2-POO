package dados;

public class Jogo {
    private int codigo;
    private String nome;
    private int ano;
    private double valorDiario;
    private Categoria categoria;
    private Contrato contrato;

    public Jogo(int codigo, String nome, int ano, double valorDiario, Categoria categoria) {
        this.codigo = codigo;
        this.nome = nome;
        this.ano = ano;
        this.valorDiario = valorDiario;
        this.categoria = categoria;
        this.contrato = null;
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

    public Contrato getContrato() {
        return this.contrato;
    }

}
