package com.example.tela;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.CartaoCredito;
import dados.FormaPagamento;
import dados.Pix;

@Route(value = "relatorio-formas-pagamento")
@PageTitle("Relatório de formas de pagamento")
@Menu(order = 0, icon = "vaadin:line-bar-chart", title = "Relatório de formas de pagamento")

class RelatorioFormasPagamentoView extends VerticalLayout {
    private ACMESpiele acmeSpiele;

    RelatorioFormasPagamentoView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 titulo = new H1("Relatório de formas de pagamento");
        add(titulo);

        Grid<FormaPagamento> gridFormasPagamento = new Grid<>(FormaPagamento.class, false);

        gridFormasPagamento.addColumn((FormaPagamento formaPagamento) -> {
            if (formaPagamento instanceof CartaoCredito) {
                return "Cartão de Crédito";
            }

            if (formaPagamento instanceof Pix) {
                return "Pix";
            }
            return "-";
        }).setHeader("Tipo");
        gridFormasPagamento.addColumn((FormaPagamento formaPagamento) -> formaPagamento.getCod())
                .setHeader("Código");
        gridFormasPagamento.addColumn((FormaPagamento formaPagamento) -> formaPagamento.getDiaVencimento())
                .setHeader("Dia de vencimento");
        gridFormasPagamento.addColumn((FormaPagamento formaPagamento) -> formaPagamento.getCliente().getNome())
                .setHeader("Nome do cliente");
        gridFormasPagamento.addColumn((FormaPagamento formaPagamento) -> formaPagamento.getCliente().getEmail())
                .setHeader("Email do cliente");

        gridFormasPagamento.setEmptyStateText(
                "Você ainda não possui formas de pagamento cadastradas. Cadastre uma forma de pagamento para poder visualizar o relatório.");

        gridFormasPagamento.setItems(this.acmeSpiele.getFormasPagamento());
        add(gridFormasPagamento);
    }
}
