package app;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

import catalogos.BancoClientes;
import catalogos.BancoContratos;
import catalogos.BancoJogos;
import catalogos.BancoFormasPagamento;
import dados.CartaoCredito;
import dados.Categoria;
import dados.Cliente;
import dados.Contrato;
import dados.Corporativo;
import dados.FormaPagamento;
import dados.Individual;
import dados.Pix;

@Component
public class ACMESpiele {
    private BancoClientes bancoClientes;
    private BancoJogos bancoJogos;
    private BancoContratos bancoContratos;
    private BancoFormasPagamento bancoFormasPagamento;
    

    private Queue<Contrato> filaContratosTemporaria;

    public ACMESpiele() {
        this.bancoClientes = new BancoClientes();
        this.bancoJogos = new BancoJogos();
        this.bancoContratos = new BancoContratos();
        this.bancoFormasPagamento = new BancoFormasPagamento();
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

    public List<Cliente> getClientes() {
        return this.bancoClientes.getClientes();
    }

    public boolean cadastrarFormaPagamento(int cod, int diaVencimento, Cliente cliente, String numeroPrincipal, LocalDate dataValidade) {
        FormaPagamento formaPagamento;
        
        if (dataValidade!= null) {
            formaPagamento = new CartaoCredito(cod, diaVencimento, cliente, numeroPrincipal, dataValidade);
        } else {
            formaPagamento = new Pix(cod, diaVencimento, cliente, numeroPrincipal);
        }
        
        return this.bancoFormasPagamento.cadastrarFormaPagamento(formaPagamento);
 
    }

}
