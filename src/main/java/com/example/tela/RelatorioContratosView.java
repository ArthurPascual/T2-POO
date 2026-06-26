package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "relatorio-contratos")
@PageTitle("Relatório de contratos")
@Menu(order = 0, icon = "vaadin:line-bar-chart", title = "Relatório de contratos")

class RelatorioContratosView extends VerticalLayout {
  RelatorioContratosView() {

  }
}
