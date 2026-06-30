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

        cadastrarCliente("Ana Silva", "ana.silva@email.com", "11111111111", 1, "");
        this.bancoClientes.getCliente(1).addFormaPagamento(
                new CartaoCredito(1, 3, this.bancoClientes.getCliente(1), "1234 5678 9012 3456",
                        LocalDate.of(2026, 10, 31)));
        this.bancoClientes.getCliente(1).addFormaPagamento(
                new Pix(2, 6, this.bancoClientes.getCliente(1), "12345678901234567890123456789012345678901234"));

        cadastrarCliente("Bruno Souza", "bruno.souza@email.com", "22222222222", 2, "");
        this.bancoClientes.getCliente(2).addFormaPagamento(
                new CartaoCredito(3, 6, this.bancoClientes.getCliente(2), "1234 5678 8012 3456",
                        LocalDate.of(2026, 5, 31)));

        cadastrarCliente("Carla Mendes", "carla.mendes@email.com", "33333333333", 3, "");
        this.bancoClientes.getCliente(3).addFormaPagamento(
                new Pix(4, 9, this.bancoClientes.getCliente(3), "12345678901234567880123456789012345678901234"));

        cadastrarCliente("Diego Lima", "diego.lima@email.com", "44444444444", 4, "");
        cadastrarCliente("Elisa Rocha", "elisa.rocha@email.com", "55555555555", 5, "");

        cadastrarCliente("Futuro Tech LTDA", "contato@futurotech.com", "12345678000100", 6, "Futuro Tech");
        cadastrarCliente("Horizonte Sistemas LTDA", "contato@horizontesistemas.com", "22345678000100", 7,
                "Horizonte Sistemas");
        cadastrarCliente("Infinity Comércio LTDA", "contato@infinitycomercio.com", "32345678000100", 8,
                "Infinity Comércio");
        cadastrarCliente("Matriz Soluções LTDA", "contato@matrizsolucoes.com", "42345678000100", 9, "Matriz Soluções");
        cadastrarCliente("Norte Serviços LTDA", "contato@norteservicos.com", "52345678000100", 10, "Norte Serviços");

        cadastrarJogo(29, "Sky Legends", 2021, 1, Categoria.AVENTURA);
        cadastrarJogo(24, "Castle Tactics", 2020, 2, Categoria.ESTRATEGIA);
        cadastrarJogo(19, "Turbo Drift", 2023, 3, Categoria.CORRIDA);
        cadastrarJogo(34, "Ocean Quest", 2019, 4, Categoria.AVENTURA);
        cadastrarJogo(39, "Empire Builder", 2022, 5, Categoria.ESTRATEGIA);
        cadastrarJogo(14, "Street Pulse", 2024, 6, Categoria.CORRIDA);
        cadastrarJogo(44, "Dungeon Rise", 2021, 7, Categoria.AVENTURA);
        cadastrarJogo(49, "War Grid", 2023, 8, Categoria.ESTRATEGIA);
        cadastrarJogo(27, "Nitro Arena", 2022, 9, Categoria.CORRIDA);
        cadastrarJogo(31, "Mystic Trails", 2020, 10, Categoria.AVENTURA);

        cadastrarContrato(1, LocalDate.of(2024, 6, 1), 7, this.bancoClientes.getCliente(1),
                this.bancoJogos.getJogo(29), this.bancoClientes.getCliente(1).getFormasPagamento().get(0));
        cadastrarContrato(2, LocalDate.of(2024, 6, 2), 5, this.bancoClientes.getCliente(2),
                this.bancoJogos.getJogo(24), this.bancoClientes.getCliente(2).getFormasPagamento().get(0));
        cadastrarContrato(3, LocalDate.of(2024, 6, 3), 10, this.bancoClientes.getCliente(3),
                this.bancoJogos.getJogo(19), this.bancoClientes.getCliente(3).getFormasPagamento().get(0));
        cadastrarContrato(4, LocalDate.of(2024, 6, 4), 3, this.bancoClientes.getCliente(4),
                this.bancoJogos.getJogo(34), this.bancoClientes.getCliente(4).getFormasPagamento().get(0));
        cadastrarContrato(5, LocalDate.of(2024, 6, 5), 8, this.bancoClientes.getCliente(5),
                this.bancoJogos.getJogo(39), this.bancoClientes.getCliente(5).getFormasPagamento().get(0));
        cadastrarContrato(6, LocalDate.of(2024, 6, 6), 6, this.bancoClientes.getCliente(6),
                this.bancoJogos.getJogo(14), this.bancoClientes.getCliente(6).getFormasPagamento().get(0));
        cadastrarContrato(7, LocalDate.of(2024, 6, 7), 4, this.bancoClientes.getCliente(7),
                this.bancoJogos.getJogo(44), this.bancoClientes.getCliente(7).getFormasPagamento().get(0));
        cadastrarContrato(8, LocalDate.of(2024, 6, 8), 9, this.bancoClientes.getCliente(8),
                this.bancoJogos.getJogo(49), this.bancoClientes.getCliente(8).getFormasPagamento().get(0));
        cadastrarContrato(9, LocalDate.of(2024, 6, 9), 5, this.bancoClientes.getCliente(9),
                this.bancoJogos.getJogo(27), this.bancoClientes.getCliente(9).getFormasPagamento().get(0));
        cadastrarContrato(10, LocalDate.of(2024, 6, 10), 7, this.bancoClientes.getCliente(10),
                this.bancoJogos.getJogo(31), this.bancoClientes.getCliente(10).getFormasPagamento().get(0));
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

        return this.bancoFormasPagamento.cadastrarFormaPagamento(formaPagamento);
    }

    public boolean salvarDadosEmArquivo(String nomeArquivo) {
        salvarDadosJogosEmArquivo(nomeArquivo);
        salvarDadosClientesEmArquivo(nomeArquivo);
        return true;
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
