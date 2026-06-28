package com.example.tela;

import java.time.LocalDate;
import java.util.Date;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.CartaoCredito;
import dados.Cliente;
import dados.FormaPagamento;
import dados.Pix;

@Route(value = "cadastrar-forma-pagamento")
@PageTitle("Cadastrar forma de pagamento")
@Menu(order = 0, icon = "vaadin:credit-card", title = "Cadastrar forma de pagamento")
class CadastrarFormaPagamentoView extends VerticalLayout {

    private ACMESpiele acmeSpiele;
    private Cliente clienteSelecionado;

    CadastrarFormaPagamentoView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 title = new H1("Cadastrar forma de pagamento");
        add(title);

        Grid<Cliente> gridClientes = new Grid<>(Cliente.class, false);
        gridClientes.addColumn(Cliente::getNumero).setHeader("Número");
        gridClientes.addColumn(Cliente::getNome).setHeader("Nome");
        gridClientes.addColumn(Cliente::getEmail).setHeader("Email");
        gridClientes.setItems(acmeSpiele.listarTodosClientes());
        gridClientes.setSelectionMode(Grid.SelectionMode.SINGLE);
        add(gridClientes);

        VerticalLayout formularioLayout = new VerticalLayout();
        formularioLayout.setVisible(true);
        formularioLayout.setPadding(false);

        H3 subTituloFormulario = new H3("Preencha os dados da forma de pagamento");
        formularioLayout.add(subTituloFormulario);

        IntegerField campoCod = new IntegerField("Código da forma de pagamento");
        IntegerField campoDiaVencimento = new IntegerField("Dia de vencimento (1-31)");

        ComboBox<String> comboTipo = new ComboBox<>("Tipo de pagamento");
        comboTipo.setItems("Cartão de Crédito", "Pix");

        TextField campoNumeroCartao = new TextField("Número do cartão");
        DatePicker campoValidadeCartao = new DatePicker("Validade do cartão");
        VerticalLayout camposCartaoLayout = new VerticalLayout(campoNumeroCartao, campoValidadeCartao);
        camposCartaoLayout.setPadding(false);
        camposCartaoLayout.setVisible(false);

        TextField campoChavePix = new TextField("Chave Pix");
        VerticalLayout camposPixLayout = new VerticalLayout(campoChavePix);
        camposPixLayout.setPadding(false);
        camposPixLayout.setVisible(false);

        formularioLayout.add(campoCod, campoDiaVencimento, comboTipo, camposCartaoLayout, camposPixLayout);

        comboTipo.addValueChangeListener(event -> {
            String selecao = event.getValue();
            if ("Cartão de Crédito".equals(selecao)) {
                camposCartaoLayout.setVisible(true);
                camposPixLayout.setVisible(false);
            } else if ("Pix".equals(selecao)) {
                camposCartaoLayout.setVisible(false);
                camposPixLayout.setVisible(true);
            } else {
                camposCartaoLayout.setVisible(false);
                camposPixLayout.setVisible(false);
            }
        });

        Button botaoSalvar = new Button("Salvar forma de pagamento");
        botaoSalvar.addClickListener(event -> {
            try {
                if (clienteSelecionado == null) {
                    Notification n = Notification.show("Erro: Selecione um cliente na tabela primeiro!");
                    n.addThemeVariants(NotificationVariant.LUMO_ERROR);
                    return;
                }

                int cod = campoCod.getValue();
                int diaVencimento = campoDiaVencimento.getValue();
                
                if (diaVencimento < 1 || diaVencimento > 31) {
                    Notification n = Notification.show("Erro: O dia de vencimento deve ser entre 1 e 31!");
                    n.addThemeVariants(NotificationVariant.LUMO_ERROR);
                    return;
                }

                String tipoSelecionado = comboTipo.getValue();

                FormaPagamento novaForma = null;

                if ("Cartão de Crédito".equals(tipoSelecionado)) {
                    String numCartao = campoNumeroCartao.getValue();
                    LocalDate localDate = campoValidadeCartao.getValue();

                    if (localDate == null) {
                        Notification n = Notification.show("Erro: Selecione a data de validade!");
                        n.addThemeVariants(NotificationVariant.LUMO_ERROR);
                        return;
                    }

                    Date dataValidade = java.sql.Date.valueOf(localDate);
                    novaForma = new CartaoCredito(cod, diaVencimento, numCartao, dataValidade);

                } else if ("Pix".equals(tipoSelecionado)) {
                    String chave = campoChavePix.getValue();
                    novaForma = new Pix(cod, diaVencimento, chave);
                }

                boolean sucesso = acmeSpiele.cadastrarFormaPagamentoSite(novaForma);

                if (!sucesso) {
                    Notification n = Notification.show("Erro: Código de Forma de Pagamentojá cadastrado no sistema!");
                    n.addThemeVariants(NotificationVariant.LUMO_ERROR);
                    return;
                }

                clienteSelecionado.adicionarFormaPagamento(novaForma);

                Notification n = Notification.show("Forma de pagamento vinculada com sucesso!");
                n.addThemeVariants(NotificationVariant.LUMO_SUCCESS);

                gridClientes.getSelectionModel().deselectAll();
                this.clienteSelecionado = null;
                subTituloFormulario.setText("Preencha os dados da forma de pagamento");
                campoCod.clear();
                campoDiaVencimento.clear();
                comboTipo.clear();
                campoNumeroCartao.clear();
                campoValidadeCartao.clear();
                campoChavePix.clear();

            } catch (Exception e) {
                Notification n = Notification.show("Verifique os dados digitados: " + e.getMessage());
                n.addThemeVariants(NotificationVariant.LUMO_ERROR);
            }
        });

        formularioLayout.add(botaoSalvar);
        add(formularioLayout);

        gridClientes.addSelectionListener(event -> {
            if (event.getFirstSelectedItem().isPresent()) {
                this.clienteSelecionado = event.getFirstSelectedItem().get();
                subTituloFormulario.setText("Nova forma de pagamento para: " + clienteSelecionado.getNome());
            } else {
                this.clienteSelecionado = null;
                subTituloFormulario.setText("Preencha os dados da forma de pagamento");
            }
        });
    }
}