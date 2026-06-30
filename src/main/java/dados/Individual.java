package dados;

public class Individual extends Cliente {
    private String cpf;

    public Individual(int numero, String nome, String email, String cpf) {
        super(numero, nome, email);
        this.cpf = cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public String descrever() {
        return getNumero() + ";" + getNome() + ";" + getEmail() + ";" + this.cpf;
    }

    @Override
    public String getDocumento() {
        return this.cpf;
    }
}
