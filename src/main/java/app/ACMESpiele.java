package app;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.springframework.stereotype.Component;

import catalogos.BancoClientes;
import catalogos.BancoContratos;
import catalogos.BancoFormaPagamento;
import catalogos.BancoJogos;
import dados.Cliente;
import dados.Contrato;
import dados.Corporativo;
import dados.FormaPagamento;
import dados.Individual;

@Component
public class ACMESpiele {
    private BancoClientes bancoClientes;
    private BancoJogos bancoJogos;
    private BancoContratos bancoContratos;
    private BancoFormaPagamento bancoFormaPagamento;

    private Queue<Contrato> filaContratosTemporaria;

    public ACMESpiele() {
        this.bancoClientes = new BancoClientes();
        this.bancoJogos = new BancoJogos();
        this.bancoContratos = new BancoContratos();
        this.bancoFormaPagamento = new BancoFormaPagamento();
        this.filaContratosTemporaria = new LinkedList<>();
    }

    public void inicializar() {
        carregarArquivosIniciais();
    }

    public void carregarArquivosIniciais() {
        while (!filaContratosTemporaria.isEmpty()) {
            Contrato contratoValido = filaContratosTemporaria.poll();
            bancoContratos.cadastrarContrato(contratoValido);
        }
    }

    public boolean cadastrarCliente(String nome, String email, String cpfCnpj, int numero, String nomeFantasia) {
        Cliente novoCliente;

        if (nomeFantasia != null && !nomeFantasia.isEmpty()) {
            novoCliente = new Corporativo(numero, nome, email, cpfCnpj, nomeFantasia);
        } else {
            novoCliente = new Individual(numero, nome, email, cpfCnpj);
        }

        return bancoClientes.cadastrarCliente(novoCliente);
    }

    public List<Cliente> listarTodosClientes() {
        return this.bancoClientes.getClientes();
    }

    public boolean cadastrarFormaPagamentoSite(FormaPagamento novaFormaPagamento) {
        if (novaFormaPagamento == null) {
            return false;
        }

        return bancoFormaPagamento.cadastrarFormaPagamento(novaFormaPagamento);
    }

}
