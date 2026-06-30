package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;

@Route(value = "")
@PageTitle("ACME Spiele")
@Menu(order = 0, icon = "vaadin:home", title = "Início")

class InicioView extends VerticalLayout {
    private ACMESpiele acmeSpiele;

    InicioView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        TabSheet salvarDadosTab = new TabSheet();
        salvarDadosTab.add("Salvar Dados", renderSalvarDadosTab());
        salvarDadosTab.add("Carregar Dados", renderCarregarDadosTab());
        salvarDadosTab.setWidthFull();

        add(salvarDadosTab);
    }

    public VerticalLayout renderCarregarDadosTab() {
        VerticalLayout layout = new VerticalLayout();
        return layout;
    }

    public VerticalLayout renderSalvarDadosTab() {
        H1 title = new H1("Salvar dados do banco em arquivo CSV");
        add(title);

        TextField campoNomeArquivo = new TextField("Nome do arquivo");
        campoNomeArquivo.setRequired(true);
        add(campoNomeArquivo);

        Button btnSalvarDados = new Button("Salvar Dados");

        btnSalvarDados.addClickListener(event -> {
            boolean salvouComSucesso = this.acmeSpiele.salvarDadosEmArquivo(campoNomeArquivo.getValue());

            if (salvouComSucesso) {
                Notification sucesso = Notification.show("Dados salvos com sucesso no arquivo!");
                sucesso.addThemeVariants(NotificationVariant.SUCCESS);
                return;
            }

            Notification erro = Notification.show("Erro ao tentar salvar os arquivos.");
            erro.addThemeVariants(NotificationVariant.ERROR);
        });

        VerticalLayout layout = new VerticalLayout();
        layout.add(title, campoNomeArquivo, btnSalvarDados);

        return layout;
    }
}
