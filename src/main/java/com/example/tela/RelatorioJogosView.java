package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.Jogo;

@Route(value = "relatorio-jogos")
@PageTitle("Relatório de jogos")
@Menu(order = 0, icon = "vaadin:line-bar-chart", title = "Relatório de jogos")

class RelatorioJogosView extends VerticalLayout {
    private ACMESpiele acmeSpiele;

    RelatorioJogosView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 titulo = new H1("Relatório de jogos");
        add(titulo);

        Grid<Jogo> gridJogos = new Grid<>(Jogo.class, false);
        gridJogos.addColumn((Jogo jogo) -> jogo.getCodigo()).setHeader("Código");
        gridJogos.addColumn((Jogo jogo) -> jogo.getNome()).setHeader("Nome");
        gridJogos.addColumn((Jogo jogo) -> jogo.getAno()).setHeader("Ano");
        gridJogos.addColumn((Jogo jogo) -> jogo.getValorDiario()).setHeader("Valor diário");
        gridJogos.addColumn((Jogo jogo) -> jogo.getCategoria().name()).setHeader("Categoria");
        gridJogos.addColumn((Jogo jogo) -> jogo.estaContratado() ? "Sim" : "Não").setHeader("Está contratado?");
        gridJogos.setEmptyStateText(
                "Você ainda não possui jogos cadastrados. Cadastre um jogo para poder visualizar o relatório.");

        gridJogos.setItems(this.acmeSpiele.getJogos());

        add(gridJogos);
    }
}
