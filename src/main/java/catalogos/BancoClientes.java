package catalogos;

import java.util.ArrayList;
import java.util.List;

import dados.Cliente;
import dados.Contrato;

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

    public List<Cliente> getClientesMaiorMontanteContratos() {
        List<Cliente> clientesMaiorMontanteContratos = new ArrayList<>();
        double maiorMontanteContratos = 0.0;

        for (Cliente cliente : this.clientes) {
            double montanteContratos = cliente.getMontanteContratos();
            if (montanteContratos > maiorMontanteContratos) {
                maiorMontanteContratos = montanteContratos;
                clientesMaiorMontanteContratos.clear();
                clientesMaiorMontanteContratos.add(cliente);
            } else if (montanteContratos == maiorMontanteContratos) {
                clientesMaiorMontanteContratos.add(cliente);
            }
        }

        return clientesMaiorMontanteContratos;
    }

    public Cliente getCliente(int numero) {
        for (Cliente cliente : this.clientes) {
            if (cliente.getNumero() == numero) {
                return cliente;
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