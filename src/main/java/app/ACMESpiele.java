package app;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.Scanner;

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
    private Scanner leituraDeArquivo = new Scanner(System.in);

    public ACMESpiele() {
        this.bancoClientes = new BancoClientes();
        this.bancoJogos = new BancoJogos();
        this.bancoContratos = new BancoContratos();
        this.bancoFormasPagamento = new BancoFormasPagamento();
    }

    public void inicializar() {
        carregarArquivosIniciais();
    }

    public void carregarArquivosIniciais() {
        carregarDadosDeArquivo("CLIENTESINICIAL", "Clientes");

        carregarDadosDeArquivo("JOGOSINICIAL", "Jogos");

        carregarDadosDeArquivo("FORMASPAGAMENTOINICIAL", "Formas de Pagamento");

        carregarDadosDeArquivo("CONTRATOSINICIAL", "Contratos");

        carregarDadosMockados();
    }

    private void carregarDadosMockados() {
        cadastrarCliente("Ana Silva", "ana.silva@email.com", "11111111111", 1, "");
        cadastrarFormaPagamento(1, 3, this.bancoClientes.getCliente(1), "1234 5678 9012 3456",
                LocalDate.of(2026, 10, 31));
        cadastrarFormaPagamento(2, 6, this.bancoClientes.getCliente(1),
                "12345678901234567890123456789012345678901234",
                null);

        cadastrarCliente("Bruno Souza", "bruno.souza@email.com", "22222222222", 2,
                "");
        cadastrarFormaPagamento(3, 6, this.bancoClientes.getCliente(2), "1234 5678 8012 3456",
                LocalDate.of(2026, 5, 31));

        cadastrarCliente("Carla Mendes", "carla.mendes@email.com", "33333333333", 3,
                "");
        cadastrarFormaPagamento(4, 9, this.bancoClientes.getCliente(3),
                "12345678901234567880123456789012345678901234",
                null);

        cadastrarCliente("Diego Lima", "diego.lima@email.com", "44444444444", 4, "");
        cadastrarCliente("Elisa Rocha", "elisa.rocha@email.com", "55555555555", 5,
                "");

        cadastrarCliente("Futuro Tech LTDA", "contato@futurotech.com",
                "12345678000100", 6, "Futuro Tech");
        cadastrarCliente("Horizonte Sistemas LTDA", "contato@horizontesistemas.com",
                "22345678000100", 7,
                "Horizonte Sistemas");
        cadastrarCliente("Infinity Comércio LTDA", "contato@infinitycomercio.com",
                "32345678000100", 8,
                "Infinity Comércio");
        cadastrarCliente("Matriz Soluções LTDA", "contato@matrizsolucoes.com",
                "42345678000100", 9, "Matriz Soluções");
        cadastrarCliente("Norte Serviços LTDA", "contato@norteservicos.com",
                "52345678000100", 10, "Norte Serviços");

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

        cadastrarContrato(1, LocalDate.of(2024, 6, 1), 7,
                this.bancoClientes.getCliente(1),
                this.bancoJogos.getJogo(29),
                this.bancoClientes.getCliente(1).getFormasPagamento().get(0));
        cadastrarContrato(2, LocalDate.of(2024, 6, 2), 5,
                this.bancoClientes.getCliente(2),
                this.bancoJogos.getJogo(24),
                this.bancoClientes.getCliente(2).getFormasPagamento().get(0));
        cadastrarContrato(3, LocalDate.of(2024, 6, 3), 10,
                this.bancoClientes.getCliente(3),
                this.bancoJogos.getJogo(19),
                this.bancoClientes.getCliente(3).getFormasPagamento().get(0));
        cadastrarContrato(4, LocalDate.of(2024, 6, 4), 3,
                this.bancoClientes.getCliente(4),
                this.bancoJogos.getJogo(34),
                this.bancoClientes.getCliente(4).getFormasPagamento().get(0));
        cadastrarContrato(5, LocalDate.of(2024, 6, 5), 8,
                this.bancoClientes.getCliente(5),
                this.bancoJogos.getJogo(39),
                this.bancoClientes.getCliente(5).getFormasPagamento().get(0));
        cadastrarContrato(6, LocalDate.of(2024, 6, 6), 6,
                this.bancoClientes.getCliente(6),
                this.bancoJogos.getJogo(14),
                this.bancoClientes.getCliente(6).getFormasPagamento().get(0));
        cadastrarContrato(7, LocalDate.of(2024, 6, 7), 4,
                this.bancoClientes.getCliente(7),
                this.bancoJogos.getJogo(44),
                this.bancoClientes.getCliente(7).getFormasPagamento().get(0));
        cadastrarContrato(8, LocalDate.of(2024, 6, 8), 9,
                this.bancoClientes.getCliente(8),
                this.bancoJogos.getJogo(49),
                this.bancoClientes.getCliente(8).getFormasPagamento().get(0));
        cadastrarContrato(9, LocalDate.of(2024, 6, 9), 5,
                this.bancoClientes.getCliente(9),
                this.bancoJogos.getJogo(27),
                this.bancoClientes.getCliente(9).getFormasPagamento().get(0));
        cadastrarContrato(10, LocalDate.of(2024, 6, 10), 7,
                this.bancoClientes.getCliente(10),
                this.bancoJogos.getJogo(31),
                this.bancoClientes.getCliente(10).getFormasPagamento().get(0));
    }

    public boolean cadastrarCliente(String nome, String email, String cpfCnpj, int numero, String nomeFantasia) {
        Cliente novoCliente;

        if (nomeFantasia != null && !nomeFantasia.isEmpty()) {
            novoCliente = new Corporativo(numero, nome, email, cpfCnpj, nomeFantasia);
        } else {
            novoCliente = new Individual(numero, nome, email, cpfCnpj);
        }

        return this.bancoClientes.cadastrarCliente(novoCliente);
    }

    public List<Cliente> getClientes() {
        return this.bancoClientes.getClientes();
    }

    public boolean cadastrarContrato(int id, LocalDate data, int periodo, Cliente cliente, Jogo jogo,
            FormaPagamento formaPagamento) {
        if (cliente == null || jogo == null || formaPagamento == null) {
            return false;
        }
        Contrato novoContrato = new Contrato(id, data, periodo, cliente, jogo, formaPagamento);

        boolean contratoCadastratoBancoContratos = this.bancoContratos.cadastrarContrato(novoContrato);
        if (!contratoCadastratoBancoContratos) {
            return false;
        }

        boolean contratoCadastradoCliente = cliente.addContrato(novoContrato);
        if (!contratoCadastradoCliente) {
            return false;
        }

        return true;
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

    public List<FormaPagamento> getFormasPagamento() {
        return this.bancoFormasPagamento.getFormasPagamento();
    }

    public boolean removerContrato(int id) {
        return this.bancoContratos.removerContrato(id);
    }

    public List<Jogo> getJogosMaiorValorDiario() {
        return this.bancoJogos.getJogosMaiorValorDiario();
    }

    public List<Contrato> getContratosMaiorValorFinal() {
        return this.bancoContratos.getContratosMaiorValorFinal();
    }

    public List<Cliente> getClientesMaiorMontanteContratos() {
        return this.bancoClientes.getClientesMaiorMontanteContratos();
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

    public boolean carregarDadosDeArquivo(String nomeArquivoOrigem, String nomeBancoDestino) {
        String nomeArquivoComExtensao = nomeArquivoOrigem + ".csv";
        try (BufferedReader entrada = new BufferedReader(new FileReader(nomeArquivoComExtensao))) {
            leituraDeArquivo = new Scanner(entrada);
            Locale.setDefault(Locale.ENGLISH);
            leituraDeArquivo.useLocale(Locale.ENGLISH);

            if (nomeBancoDestino.equals("Clientes")) {
                leituraDeArquivo.nextLine();

                while (leituraDeArquivo.hasNextLine()) {
                    String linha = leituraDeArquivo.nextLine();
                    String[] linhaDividida = linha.split(";");
                    int numero = Integer.parseInt(linhaDividida[0]);
                    String nome = linhaDividida[1];
                    String email = linhaDividida[2];
                    String tipo = linhaDividida[3];
                    String cpfCnpj = linhaDividida[4];

                    String nomeFantasia = null;
                    if (tipo.equals("2")) {
                        nomeFantasia = linhaDividida[5];
                    }

                    cadastrarCliente(nome, email, cpfCnpj, numero, nomeFantasia);
                }
            } else if (nomeBancoDestino.equals("Formas de Pagamento")) {
                leituraDeArquivo.nextLine();

                while (leituraDeArquivo.hasNextLine()) {
                    String linha = leituraDeArquivo.nextLine();
                    String[] linhaDividida = linha.split(";");
                    int cod = Integer.parseInt(linhaDividida[0]);
                    int diaVencimento = Integer.parseInt(linhaDividida[1]);
                    int numeroCliente = Integer.parseInt(linhaDividida[2]);

                    Cliente cliente = this.bancoClientes.getCliente(numeroCliente);

                    String numeroPrincipal = linhaDividida[4];

                    LocalDate dataValidade = null;
                    if (linhaDividida.length > 5 && !linhaDividida[5].isEmpty()) {
                        String[] dataInicioDividida = linhaDividida[5].split("/");
                        int dia = Integer.parseInt(dataInicioDividida[0]);
                        int mes = Integer.parseInt(dataInicioDividida[1]);
                        int ano = Integer.parseInt(dataInicioDividida[2]);
                        dataValidade = LocalDate.of(ano, mes, dia);
                    }

                    cadastrarFormaPagamento(cod, diaVencimento, cliente, numeroPrincipal, dataValidade);
                }
            } else if (nomeBancoDestino.equals("Jogos")) {
                leituraDeArquivo.nextLine();

                while (leituraDeArquivo.hasNextLine()) {
                    String linha = leituraDeArquivo.nextLine();
                    String[] linhaDividida = linha.split(";");
                    int codigo = Integer.parseInt(linhaDividida[0]);
                    String nome = linhaDividida[1];
                    int ano = Integer.parseInt(linhaDividida[2]);
                    double valorDiario = Double.parseDouble(linhaDividida[3]);
                    Categoria categoria = Categoria.valueOf(linhaDividida[4]);
                    cadastrarJogo(codigo, nome, ano, valorDiario, categoria);
                }
            } else if (nomeBancoDestino.equals("Contratos")) {
                leituraDeArquivo.nextLine();
                Queue<Contrato> filaContratosAux = new LinkedList<Contrato>();

                while (leituraDeArquivo.hasNextLine()) {
                    String linha = leituraDeArquivo.nextLine();
                    String[] linhaDividida = linha.split(";");
                    int id = Integer.parseInt(linhaDividida[0]);

                    String[] dataInicioDividida = linhaDividida[1].split("/");
                    int dia = Integer.parseInt(dataInicioDividida[0]);
                    int mes = Integer.parseInt(dataInicioDividida[1]);
                    int ano = Integer.parseInt(dataInicioDividida[2]);
                    LocalDate dataInicio = LocalDate.of(ano, mes, dia);

                    int periodo = Integer.parseInt(linhaDividida[2]);
                    int numeroCliente = Integer.parseInt(linhaDividida[3]);
                    Cliente cliente = this.bancoClientes.getCliente(numeroCliente);
                    int codigoJogo = Integer.parseInt(linhaDividida[4]);
                    Jogo jogo = this.bancoJogos.getJogo(codigoJogo);
                    int codFormaPagamento = Integer.parseInt(linhaDividida[5]);
                    FormaPagamento formaPagamento = this.bancoFormasPagamento.getFormaPagamento(codFormaPagamento);

                    if (cliente == null || jogo == null || formaPagamento == null) {
                        System.out.println(
                                "Erro ao cadastrar contrato: Cliente, Jogo ou Forma de Pagamento não encontrado.");
                        return false;
                    }

                    Contrato novoContrato = new Contrato(id, dataInicio, periodo, cliente, jogo, formaPagamento);
                    filaContratosAux.offer(novoContrato);

                    cadastrarContrato(id, dataInicio, periodo, cliente, jogo, formaPagamento);
                }

                while (!filaContratosAux.isEmpty()) {
                    Contrato contrato = filaContratosAux.poll();
                    cadastrarContrato(contrato.getId(), contrato.getData(), contrato.getPeriodo(),
                            contrato.getCliente(), contrato.getJogo(), contrato.getFormaPagamento());
                }
            } else {
                System.out.println("Banco de dados destino inválido: " + nomeBancoDestino);
                return false;
            }

            leituraDeArquivo.close();
            return true;
        } catch (IOException e) {
            System.out.println("Erro ao carregar dados do arquivo: " + nomeArquivoComExtensao + " - " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
            return false;
        }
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
