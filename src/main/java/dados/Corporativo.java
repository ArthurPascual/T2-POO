package dados;

public class Corporativo extends Cliente {
    private String cnpj;
    private String nomeFantasia;

    public Corporativo(int numero, String nome, String email, String cnpj, String nomeFantasia) {
        super(numero, nome, email);
        this.cnpj = cnpj;
        this.nomeFantasia = nomeFantasia;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNomeFantasia() {
        return this.nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    @Override
    public String descrever() {
        return getNumero() + ";" + getNome() + ";" + getEmail() + ";" + this.cnpj + ";" + this.nomeFantasia;
    }

    @Override
    public String getDocumento() {
        return this.cnpj;
    }
}