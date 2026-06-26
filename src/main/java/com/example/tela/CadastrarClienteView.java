package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "cadastrar-cliente")
@PageTitle("Cadastrar cliente")
@Menu(order = 0, icon = "vaadin:user", title = "Cadastrar cliente")

class CadastrarClienteView extends VerticalLayout {
    CadastrarClienteView() {

    }
}
