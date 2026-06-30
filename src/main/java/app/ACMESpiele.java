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

        boolean formaPagamentoCadastradaBancoFormasPagamento = this.bancoFormasPagamento
                .cadastrarFormaPagamento(formaPagamento);
        if (!formaPagamentoCadastradaBancoFormasPagamento) {
            return false;
        }

        boolean formaPagamentoCadastradaCliente = cliente.addFormaPagamento(formaPagamento);
        if (!formaPagamentoCadastradaCliente) {
            return false;
        }

        return true;
    }

    public boolean salvarDadosEmArquivo(String nomeArquivo) {
        salvarDadosJogosEmArquivo(nomeArquivo);
        salvarDadosClientesEmArquivo(nomeArquivo);
        salvarDadosFormasPagamentoEmArquivo(nomeArquivo);
        salvarDadosContratosEmArquivo(nomeArquivo);
        return true;
    }

    private boolean salvarDadosContratosEmArquivo(String nomeArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo + " - Contratos.csv"))) {

            writer.println(
                    "ID;Dia de Início;Período do contrato;Número do cliente;Nome do cliente;E-mail do cliente;Código do jogo;Nome do jogo;Ano do jogo;Valor diário do jogo;Categoria do jogo;Tipo de forma de pagamento;Código da forma de pagamento;Dia de vencimento da forma de pagamento");

            for (Contrato contrato : this.bancoContratos.getContratos()) {
                String tipoFormaPagamento = "";

                if (contrato.getFormaPagamento() instanceof CartaoCredito) {
                    tipoFormaPagamento = "Cartão de Crédito";
                } else if (contrato.getFormaPagamento() instanceof Pix) {
                    tipoFormaPagamento = "Pix";
                }

                writer.println(contrato.getId() + ";" + contrato.getData() + ";"
                        + contrato.getPeriodo() + ";" + contrato.getCliente().getNumero() + ";"
                        + contrato.getCliente().getNome() + ";"
                        + contrato.getCliente().getEmail() + ";" + contrato.getJogo().getCodigo() + ";"
                        + contrato.getJogo().getNome() + ";" + contrato.getJogo().getAno() + ";"
                        + contrato.getJogo().getValorDiario() + ";" + contrato.getJogo().getCategoria().name() + ";"
                        + tipoFormaPagamento + ";" + contrato.getFormaPagamento().getCod() + ";"
                        + contrato.getFormaPagamento().getDiaVencimento());
            }

            return true;

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo de formas de pagamento: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
            return false;
        }
    }

    private boolean salvarDadosFormasPagamentoEmArquivo(String nomeArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo + " - FormasPagamento.csv"))) {

            writer.println(
                    "Codigo;Dia de vencimento;Número do cliente;Nome do cliente;E-mail do cliente;Número ou chave;Data de validade");

            for (FormaPagamento formaPagamento : this.bancoFormasPagamento.getFormasPagamento()) {
                String numeroOuChave = "";
                String dataValidade = "";
                String tipoFormaPagamento = "";

                if (formaPagamento instanceof CartaoCredito) {
                    numeroOuChave = ";";
                    numeroOuChave += ((CartaoCredito) formaPagamento).getNumero();
                    dataValidade = ";";
                    dataValidade += ((CartaoCredito) formaPagamento).getValidade().toString();
                    tipoFormaPagamento = "Cartão de Crédito";
                } else if (formaPagamento instanceof Pix) {
                    numeroOuChave = ";";
                    numeroOuChave += ((Pix) formaPagamento).getChave();
                    tipoFormaPagamento = "Pix";
                }

                writer.println(formaPagamento.getCod() + ";" + tipoFormaPagamento + ";"
                        + formaPagamento.getDiaVencimento() + ";"
                        + formaPagamento.getCliente().getNumero() + ";" + formaPagamento.getCliente().getNome() + ";"
                        + formaPagamento.getCliente().getEmail() + numeroOuChave + dataValidade);
            }

            return true;

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo de formas de pagamento: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
            return false;
        }
    }

    private boolean salvarDadosClientesEmArquivo(String nomeArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo + " - Clientes.csv"))) {

            writer.println("Numero;Nome;E-mail;CPF/CNPJ;Nome fantasia");

            for (Cliente cliente : this.bancoClientes.getClientes()) {
                String nomeFantasia = "";
                if (cliente instanceof Corporativo) {
                    nomeFantasia = ";";
                    nomeFantasia += ((Corporativo) cliente).getNomeFantasia();
                }

                writer.println(cliente.getNumero() + ";" + cliente.getNome() + ";" + cliente.getEmail() + ";"
                        + cliente.getDocumento() + nomeFantasia);
            }

            return true;

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo de jogos: " + e.getMessage());
            // Se algo der errado, retorna falso para a tela
            return false;
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
            return false;
        }
    }

    private boolean salvarDadosJogosEmArquivo(String nomeArquivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeArquivo + " - Jogos.csv"))) {

            writer.println("Codigo;Nome;Ano;ValorDiario;Categoria");

            for (Jogo jogo : this.bancoJogos.getJogos()) {
                writer.println(jogo.getCodigo() + ";" + jogo.getNome() + ";" + jogo.getAno() + ";"
                        + jogo.getValorDiario() + ";" + jogo.getCategoria().name());
            }

            return true;

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo de jogos: " + e.getMessage());
            // Se algo der errado, retorna falso para a tela
            return false;
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
            return false;
        }
    }
}
