package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "cadastrar-cliente")
@PageTitle("Cadastrar cliente")
@Menu(order = 0, icon = "vaadin:user", title = "Cadastrar cliente")

class CadastrarClienteView extends VerticalLayout {
    CadastrarClienteView() {
        H1 title = new H1("Cadastrar cliente");
        add(title);

        TextField campoNome = new TextField("Nome");
        campoNome.setRequired(true);
        add(campoNome);

        TextField campoEmail = new TextField("Email");
        campoEmail.setRequired(true);
        add(campoEmail);

        TextField campoCpfCnpj = new TextField("CPF/CNPJ");
        campoCpfCnpj.setRequired(true);
        add(campoCpfCnpj);

        TextField campoNomeFantasia = new TextField("Nome Fantasia");
        campoNomeFantasia.setHelperText(
                "Se esse campo estiver preenchido, será considerado cliente corporativo. Caso contrário, será considerado cliente individual.");
        add(campoNomeFantasia);

        TextField campoNumero = new TextField("Número");
        campoNumero.setRequired(true);
        campoNumero.setHelperText(
                "Esse é seu número único no sistema");
        add(campoNumero);

        Button botaoCadastrarCliente = new Button("Cadastrar cliente");
        add(botaoCadastrarCliente);
    }
}
