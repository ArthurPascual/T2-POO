package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "")
@PageTitle("ACME Spiele")
@Menu(order = 0, icon = "vaadin:home", title = "Início")

class InicioView extends VerticalLayout {
  InicioView() {

  }
}
