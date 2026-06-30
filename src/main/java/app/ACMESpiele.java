package app;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.springframework.stereotype.Component;

import catalogos.BancoClientes;
import catalogos.BancoContratos;
import catalogos.BancoJogos;
import dados.CartaoCredito;
import dados.Categoria;
import dados.Cliente;
import dados.Contrato;
import dados.Corporativo;
import dados.FormaPagamento;
import dados.Individual;
import dados.Jogo;
import dados.Pix;
import catalogos.BancoFormasPagamento;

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

    public boolean salvarDadosJogosEmArquivo(String nomeArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo + ".csv"))) {

            writer.println("Codigo;Nome;Ano;ValorDiario;Categoria");

            // Percorre a lista de jogos cadastrados e escreve linha por linha
            for (Jogo jogo : this.getJogos()) {
                writer.println(jogo.getCodigo() + ";" + jogo.getNome() + ";" + jogo.getAno() + ";"
                        + jogo.getValorDiario() + ";" + jogo.getCategoria().name());
            }

            return true;

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo de jogos: " + e.getMessage());
            // Se algo der errado, retorna falso para a tela
            return false;
        }
    }

    public List<Cliente> getClientes() {
        return this.bancoClientes.getClientes();
    }

    public boolean cadastrarContrato(int id, LocalDate data, int periodo, Cliente cliente, Jogo jogo,
            FormaPagamento formaPagamento) {
        Contrato novoContrato = new Contrato(id, data, periodo, cliente, jogo, formaPagamento);
        return bancoContratos.cadastrarContrato(novoContrato);
    }

    public boolean cadastrarJogo(int codigo, String nome, int ano, double valorDiario, Categoria categoria) {
        Jogo novoJogo = new Jogo(codigo, nome, ano, valorDiario, categoria);
        return this.bancoJogos.cadastrarJogo(novoJogo);
    }

    public List<Jogo> getJogos() {
        return this.bancoJogos.getJogos();
    }

    public List<Contrato> getContratos() {
        return this.bancoContratos.getContratos();
    }

    public boolean cadastrarFormaPagamento(int cod, int diaVencimento, Cliente cliente, String numeroPrincipal,
            LocalDate dataValidade) {
        FormaPagamento formaPagamento;

        if (dataValidade != null) {
            formaPagamento = new CartaoCredito(cod, diaVencimento, cliente, numeroPrincipal, dataValidade);
        } else {
            formaPagamento = new Pix(cod, diaVencimento, cliente, numeroPrincipal);
        }

        return this.bancoFormasPagamento.cadastrarFormaPagamento(formaPagamento);
    }

}
