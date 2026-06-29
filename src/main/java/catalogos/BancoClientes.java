package catalogos;

import java.util.ArrayList;
import java.util.List;

import dados.Cliente;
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
        List<Cliente> clientesAux = new ArrayList<>(this.clientes);
        return clientesAux;
    }


}