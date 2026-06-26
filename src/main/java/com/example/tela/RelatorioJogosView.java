package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "relatorio-jogos")
@PageTitle("Relatório de jogos")
@Menu(order = 0, icon = "vaadin:line-bar-chart", title = "Relatório de jogos")

class RelatorioJogosView extends VerticalLayout {
  RelatorioJogosView() {

  }
}
