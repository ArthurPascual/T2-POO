package dados;

public class Individual extends Cliente {
    private String cpf;

    public Individual(int numero, String nome, String email, String cpf) {
        super(numero, nome, email);
        this.cpf = cpf;
    }

    public String getCpf() {
        return this.cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public String descrever() {
        // Formato: numero;nome;email;cpf
        return getNumero() + ";" + getNome() + ";" + getEmail() + ";" + this.cpf;
    }
}
