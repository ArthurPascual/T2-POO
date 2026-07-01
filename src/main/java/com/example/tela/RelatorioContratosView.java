package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.CartaoCredito;
import dados.Contrato;
import dados.Pix;

@Route(value = "relatorio-contratos")
@PageTitle("Relatório de contratos")
@Menu(order = 0, icon = "vaadin:line-bar-chart", title = "Relatório de contratos")

class RelatorioContratosView extends VerticalLayout {
    private ACMESpiele acmeSpiele;
    private Contrato contratoSelecionado;
    Grid<Contrato> gridContratos;

    RelatorioContratosView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 titulo = new H1("Relatório de contratos");
        add(titulo);

        renderGrid();
        renderBotaoRemoverContrato();
    }

    public void renderGrid() {
        this.gridContratos = new Grid<>(Contrato.class, false);
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getId()).setHeader("ID");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getData()).setHeader("Data inicial");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getPeriodo()).setHeader("Período/duração");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getCliente().getNumero())
                .setHeader("Número do cliente");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getCliente().getNome())
                .setHeader("Nome do cliente");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getCliente().getEmail())
                .setHeader("Email do cliente");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getCodigo())
                .setHeader("Código do jogo");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getNome())
                .setHeader("Nome do jogo");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getAno())
                .setHeader("Ano do jogo");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getValorDiario())
                .setHeader("Valor diário do jogo");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getCategoria())
                .setHeader("Categoria do jogo");
        this.gridContratos.addColumn(
                (Contrato contrato) -> contrato.getFormaPagamento() instanceof CartaoCredito
                        ? "Cartão de crédito"
                        : "Pix")
                .setHeader("Forma de pagamento");
        this.gridContratos.addColumn((Contrato contrato) -> contrato.getFormaPagamento().getCod())
                .setHeader("Código da forma de pagamento");
        gridContratos
                .addColumn((Contrato contrato) -> contrato.getFormaPagamento().getDiaVencimento())
                .setHeader("Código da forma de pagamento");
        this.gridContratos.addColumn((Contrato contrato) -> {
            if (contrato.getFormaPagamento() instanceof CartaoCredito) {
                return ((CartaoCredito) contrato.getFormaPagamento()).getNumero();
            }

            return ((Pix) contrato.getFormaPagamento()).getChave();
        }).setHeader("Número do cartão ou chave Pix");
        this.gridContratos.addColumn((Contrato contrato) -> {
            if (contrato.getFormaPagamento() instanceof CartaoCredito) {
                return ((CartaoCredito) contrato.getFormaPagamento()).getValidade()
                        .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            }

            return "-";
        }).setHeader("Vencimento do cartão");

        this.gridContratos.setEmptyStateText(
                "Você ainda não possui contratos cadastrados. Cadastre um contrato para poder visualizar o relatório.");
        this.gridContratos.addColumn(
                (Contrato contrato) -> String.valueOf(
                        contrato.calculaValorFinal()))
                .setHeader("Valor total do contrato");

        atualizarGridContratos();

        this.gridContratos.addSelectionListener(event -> {
            if (event.getFirstSelectedItem().isPresent()) {
                this.contratoSelecionado = event.getFirstSelectedItem().get();
            }
        });

        add(gridContratos);
    }

    private void renderBotaoRemoverContrato() {
        Button botaoRemoverContrato = new Button("Remover contrato selecionado");
        botaoRemoverContrato.addClickListener(event -> {
            boolean removidoSucesso = this.acmeSpiele.removerContrato(this.contratoSelecionado.getId());

            if (!removidoSucesso) {
                Notification notificationError = Notification
                        .show("Erro ao remover contrato. Tente novamente.");
                notificationError.addThemeVariants(NotificationVariant.ERROR);
                return;
            }

            this.contratoSelecionado = null;
            Notification notificationSuccess = Notification.show("Contrato removido com sucesso!");
            notificationSuccess.addThemeVariants(NotificationVariant.SUCCESS);
            atualizarGridContratos();

        });
        add(botaoRemoverContrato);
    }

    private void atualizarGridContratos() {
        this.gridContratos.setItems(this.acmeSpiele.getContratos());
    }
}
