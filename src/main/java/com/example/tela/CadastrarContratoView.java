package com.example.tela;

import com.vaadin.flow.router.Menu;

import java.time.LocalDate;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.Cliente;
import dados.FormaPagamento;
import dados.Jogo;

@Route(value = "cadastrar-contrato")
@PageTitle("Cadastrar contrato")
@Menu(order = 0, icon = "vaadin:file-text", title = "Cadastrar contrato")

class CadastrarContratoView extends VerticalLayout {
    private ACMESpiele acmeSpiele;
    private Cliente clienteSelecionado;
    private Jogo jogoSelecionado;
    private FormaPagamento formaPagamentoSelecionada;
    private Grid<FormaPagamento> gridFormasPagamento;
    IntegerField campoId = new IntegerField("ID");
    DatePicker campoDataInicio = new DatePicker("Data de início");
    IntegerField campoPeriodo = new IntegerField("Período em dias");

    CadastrarContratoView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 titulo = new H1("Cadastrar contrato");
        add(titulo);

        renderGridClientes();
        renderGridJogos();
        renderFormasPagamento();
        renderCampos();
        renderBotaoCadastrarContrato();
    }

    private void renderGridClientes() {
        H2 subtituloClientes = new H2("Selecione um cliente:");
        add(subtituloClientes);

        Grid<Cliente> gridClientes = new Grid<>(Cliente.class, false);
        gridClientes.addColumn((Cliente cliente) -> cliente.getNumero()).setHeader("Número");
        gridClientes.addColumn((Cliente cliente) -> cliente.getNome()).setHeader("Nome");
        gridClientes.addColumn((Cliente cliente) -> cliente.getEmail()).setHeader("Email");
        gridClientes.setItems(this.acmeSpiele.getClientes());
        gridClientes.setEmptyStateText(
                "Você ainda não possui clientes cadastrados. Cadastre um cliente para poder cadastrar um contrato.");
        gridClientes.addItemClickListener(event -> {
            this.clienteSelecionado = event.getItem();
            this.formaPagamentoSelecionada = null;
            updateFormasPagamentoGrid();
        });
        add(gridClientes);
    }

    private void renderGridJogos() {
        H2 subtituloJogos = new H2("Selecione um jogo:");
        add(subtituloJogos);

        Grid<Jogo> gridJogos = new Grid<>(Jogo.class, false);
        gridJogos.addColumn((Jogo jogo) -> jogo.getCodigo()).setHeader("Código");
        gridJogos.addColumn((Jogo jogo) -> jogo.getNome()).setHeader("Nome");
        gridJogos.addColumn((Jogo jogo) -> jogo.getAno()).setHeader("Ano");
        gridJogos.addColumn((Jogo jogo) -> jogo.getValorDiario()).setHeader("Valor diário");
        gridJogos.setItems(this.acmeSpiele.getJogos());
        gridJogos.setEmptyStateText(
                "Você ainda não possui jogos cadastrados. Cadastre um jogo para poder cadastrar um contrato.");
        gridJogos.addItemClickListener(event -> this.jogoSelecionado = event.getItem());
        add(gridJogos);
    }

    private void renderFormasPagamento() {
        H2 subtituloPagamento = new H2("Selecione a forma de pagamento:");
        add(subtituloPagamento);

        this.gridFormasPagamento = new Grid<>(FormaPagamento.class, false);
        this.gridFormasPagamento.addColumn((FormaPagamento formaPagamento) -> {
            if (formaPagamento instanceof dados.CartaoCredito) {
                return "Cartão de crédito";
            }

            if (formaPagamento instanceof dados.Pix) {
                return "Pix";
            }

            return "Forma de pagamento desconhecida";
        }).setHeader("Tipo");
        this.gridFormasPagamento
                .addColumn((FormaPagamento formaPagamento) -> formaPagamento.getDiaVencimento()
                        .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .setHeader("Data de vencimento");
        this.gridFormasPagamento.addColumn((FormaPagamento formaPagamento) -> {
            if (formaPagamento instanceof dados.CartaoCredito) {
                return ((dados.CartaoCredito) formaPagamento).getNumero();
            }

            if (formaPagamento instanceof dados.Pix) {
                return ((dados.Pix) formaPagamento).getChave();
            }

            return "Forma de pagamento desconhecida";
        }).setHeader("Número/Chave");

        this.gridFormasPagamento.setEmptyStateText(
                "Esse cliente não possui formas de pagamento cadastradas. Cadastre uma forma de pagamento para poder cadastrar um contrato.");

        updateFormasPagamentoGrid();

        this.gridFormasPagamento.addItemClickListener(event -> {
            this.formaPagamentoSelecionada = event.getItem();
        });
        add(this.gridFormasPagamento);
    }

    private void updateFormasPagamentoGrid() {
        if (this.clienteSelecionado != null) {
            this.gridFormasPagamento.setItems(this.clienteSelecionado.getFormasPagamento());
        }
    }

    private void renderCampos() {
        this.campoId.setRequired(true);
        this.campoId.setHelperText(
                "Esse é seu ID único no sistema");
        add(this.campoId);

        this.campoDataInicio.setRequired(true);
        this.campoDataInicio.setRequired(true);
        add(this.campoDataInicio);

        this.campoPeriodo.setRequired(true);
        add(this.campoPeriodo);
    }

    private void renderBotaoCadastrarContrato() {
        Button botaoCadastrarContrato = new Button("Cadastrar cliente");
        botaoCadastrarContrato.addClickListener(event -> {
            int id = campoId.getValue();
            LocalDate dataInicio = campoDataInicio.getValue();
            int periodo = campoPeriodo.getValue();

            boolean contratoCadastradoComSucesso = this.acmeSpiele.cadastrarContrato(id, dataInicio, periodo,
                    clienteSelecionado, jogoSelecionado, formaPagamentoSelecionada);

            if (!contratoCadastradoComSucesso) {
                Notification notificationError = Notification.show(
                        "Erro ao cadastrar contrato. Verifique se o ID já está em uso ou se o jogo já está contratado.");
                notificationError.addThemeVariants(NotificationVariant.ERROR);
                return;
            }

            Notification notificationSuccess = Notification.show("Contrato cadastrado com sucesso!");
            notificationSuccess.addThemeVariants(NotificationVariant.SUCCESS);

            campoId.clear();
            campoDataInicio.clear();
            campoPeriodo.clear();
        });
        add(botaoCadastrarContrato);
    }
}
