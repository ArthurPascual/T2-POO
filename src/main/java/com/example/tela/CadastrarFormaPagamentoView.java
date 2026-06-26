package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "cadastrar-forma-pagamento")
@PageTitle("Cadastrar forma de pagamento")
@Menu(order = 0, icon = "vaadin:credit-card", title = "Cadastrar forma de pagamento")

class CadastrarFormaPagamentoView extends VerticalLayout {
  CadastrarFormaPagamentoView() {

  }
}
