package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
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

    RelatorioContratosView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 titulo = new H1("Relatório de contratos");
        add(titulo);

        Grid<Contrato> gridContratos = new Grid<>(Contrato.class, false);
        gridContratos.addColumn((Contrato contrato) -> contrato.getId()).setHeader("ID");
        gridContratos.addColumn((Contrato contrato) -> contrato.getData()).setHeader("Data inicial");
        gridContratos.addColumn((Contrato contrato) -> contrato.getPeriodo()).setHeader("Período/duração");
        gridContratos.addColumn((Contrato contrato) -> contrato.getCliente().getNumero())
                .setHeader("Número do cliente");
        gridContratos.addColumn((Contrato contrato) -> contrato.getCliente().getNome())
                .setHeader("Nome do cliente");
        gridContratos.addColumn((Contrato contrato) -> contrato.getCliente().getEmail())
                .setHeader("Email do cliente");
        gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getCodigo())
                .setHeader("Código do jogo");
        gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getNome()).setHeader("Nome do jogo");
        gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getAno()).setHeader("Ano do jogo");
        gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getValorDiario())
                .setHeader("Valor diário do jogo");
        gridContratos.addColumn((Contrato contrato) -> contrato.getJogo().getCategoria())
                .setHeader("Categoria do jogo");
        gridContratos.addColumn(
                (Contrato contrato) -> contrato.getFormaPagamento() instanceof CartaoCredito
                        ? "Cartão de crédito"
                        : "Pix")
                .setHeader("Forma de pagamento");
        gridContratos.addColumn((Contrato contrato) -> contrato.getFormaPagamento().getCod())
                .setHeader("Código da forma de pagamento");
        gridContratos
                .addColumn((Contrato contrato) -> contrato.getFormaPagamento().getDiaVencimento())
                .setHeader("Código da forma de pagamento");
        gridContratos.addColumn((Contrato contrato) -> {
            if (contrato.getFormaPagamento() instanceof CartaoCredito) {
                return ((CartaoCredito) contrato.getFormaPagamento()).getNumero();
            }

            return ((Pix) contrato.getFormaPagamento()).getChave();
        }).setHeader("Número do cartão ou chave Pix");
        gridContratos.addColumn((Contrato contrato) -> {
            if (contrato.getFormaPagamento() instanceof CartaoCredito) {
                return ((CartaoCredito) contrato.getFormaPagamento()).getValidade()
                        .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            }

            return "-";
        }).setHeader("Vencimento do cartão");

        gridContratos.setEmptyStateText(
                "Você ainda não possui contratos cadastrados. Cadastre um contrato para poder visualizar o relatório.");
        gridContratos.addColumn(
                (Contrato contrato) -> String.valueOf(
                        contrato.calculaValorFinal()))
                .setHeader("Valor total do contrato");

        gridContratos.setItems(this.acmeSpiele.getContratos());
        add(gridContratos);
    }
}
