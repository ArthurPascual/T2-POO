package com.example.tela;

import app.ACMESpiele;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "cadastrar-cliente")
@PageTitle("Cadastrar cliente")
@Menu(order = 0, icon = "vaadin:user", title = "Cadastrar cliente")

class CadastrarClienteView extends VerticalLayout {
    private ACMESpiele acmeSpiele;

    CadastrarClienteView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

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

        IntegerField campoNumero = new IntegerField("Número");
        campoNumero.setRequired(true);
        campoNumero.setHelperText(
                "Esse é seu número único no sistema");
        add(campoNumero);

        TextField campoNomeFantasia = new TextField("Nome Fantasia");
        campoNomeFantasia.setHelperText(
                "Se esse campo estiver preenchido, será considerado cliente corporativo. Caso contrário, será considerado cliente individual.");
        add(campoNomeFantasia);

        Button botaoCadastrarCliente = new Button("Cadastrar cliente");
        botaoCadastrarCliente.addClickListener(event -> {
            String nome = campoNome.getValue();
            String email = campoEmail.getValue();
            String cpfCnpj = campoCpfCnpj.getValue();
            String nomeFantasia = campoNomeFantasia.getValue();
            int numero = campoNumero.getValue();

            boolean clienteCadastradoComSucesso = this.acmeSpiele.cadastrarCliente(nome, email, cpfCnpj, numero,
                    nomeFantasia);

            if (!clienteCadastradoComSucesso) {
                Notification notificationError = Notification.show("Número de cliente já existe. Tente outro.");
                notificationError.addThemeVariants(NotificationVariant.ERROR);
                return;
            }

            Notification notificationSuccess = Notification.show("Cliente cadastrado com sucesso!");
            notificationSuccess.addThemeVariants(NotificationVariant.SUCCESS);

            campoNome.clear();
            campoEmail.clear();
            campoCpfCnpj.clear();
            campoNomeFantasia.clear();
            campoNumero.clear();
        });
        add(botaoCadastrarCliente);
    }
}
