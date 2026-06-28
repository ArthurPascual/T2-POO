package com.example.tela;

import com.vaadin.flow.router.Menu;

import java.util.List;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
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

    List<Jogo> listaDeJogos = acmeSpiele.getJogos();

    H3 titulo = new H3("Relatório Geral de Jogos");
    add(titulo);

    if(listaDeJogos == null || listaDeJogos.isEmpty()){
      Span mensagemErro = new Span("Erro: Não há nenhum jogo cadastrado no sistema no momento.");
      mensagemErro.getStyle().set("color", "red");
      add(mensagemErro);
    } else {

      Grid<Jogo> tabelaJogos = new Grid<>(Jogo.class, false);

      tabelaJogos.addColumn(jogo -> jogo.getCodigo()).setHeader("Código");
      tabelaJogos.addColumn(jogo -> jogo.getNome()).setHeader("Nome do jogo");
      tabelaJogos.addColumn(jogo -> jogo.getAno()).setHeader("Ano");

      tabelaJogos.addColumn(jogo -> "R$ " + jogo.getValorDiario()).setHeader("Valor Diário");

      tabelaJogos.addColumn(jogo -> jogo.getCategoria().name()).setHeader("Categoria");

      tabelaJogos.addColumn(jogo -> jogo.getContrato() == null ? "Disponível" : "Alugado").setHeader("Status");

      tabelaJogos.setItems(listaDeJogos);
      tabelaJogos.setWidthFull();
      add(tabelaJogos);
    }
  }
}
