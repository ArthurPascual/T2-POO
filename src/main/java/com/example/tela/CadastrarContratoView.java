package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "cadastrar-contrato")
@PageTitle("Cadastrar contrato")
@Menu(order = 0, icon = "vaadin:file-text", title = "Cadastrar contrato")

class CadastrarContratoView extends VerticalLayout {
  CadastrarContratoView() {

  }
}
