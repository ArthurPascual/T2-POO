package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "cadastrar-jogo")
@PageTitle("Cadastrar jogo")
@Menu(order = 0, icon = "vaadin:gamepad", title = "Cadastrar jogo")

class CadastrarJogoView extends VerticalLayout {
  CadastrarJogoView() {

  }
}
