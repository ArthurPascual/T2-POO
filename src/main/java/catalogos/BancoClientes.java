package catalogos;

import java.util.ArrayList;
import java.util.List;

import dados.Cliente;
import dados.Individual;
public class BancoClientes {
    private List<Cliente> clientes;

    public BancoClientes() {
        this.clientes = new ArrayList<>();
    }

    public boolean cadastrarCliente(Cliente cliente) {
        if (cliente == null) {
            return false;
        }

        // validar se o número já existe na coleção de clientes
        boolean clienteJaExiste = getCliente(cliente.getNumero()) != null;
        if (clienteJaExiste) {
            return false;
        }

        this.clientes.add(cliente);
        // ordenar a lista de clientes pelo número do cliente
        this.clientes.sort((c1, c2) -> Integer.compare(c1.getNumero(), c2.getNumero()));

        return true;
    }

    // pesquisar cliente por numero
    public Cliente getCliente(int numero) {
        for (Cliente c : clientes) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    // retornar lista de clientes cadastrados
    public List<Cliente> getClientes() {
        return this.clientes;
    }

    public void testeClientesIniciais () {
        Individual  c1 = new Individual(1, "Cliente 1", "cliente1@email.com", "123.456.789-00");
        Individual  c2 = new Individual(2, "Cliente 2", "cliente2@email.com", "987.654.321-00");
        Individual  c3 = new Individual(3, "Cliente 3", "cedsada2@", "111.222.333-44");
        this.clientes.add(c1);
        this.clientes.add(c2);
        this.clientes.add(c3);

    }
}