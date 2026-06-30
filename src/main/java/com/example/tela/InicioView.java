package com.example.tela;

import com.vaadin.flow.router.Menu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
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
    private List<String> campoTipoDadoItens = new ArrayList<>(
            Arrays.asList("CLIENTESINICIAL", "FORMASPAGAMENTOINICIAL", "JOGOSINICIAL", "CONTRATOSINICIAL"));

    InicioView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        TabSheet salvarDadosTab = new TabSheet();
        salvarDadosTab.add("Salvar Dados", conteudoSalvarDados());
        salvarDadosTab.add("Carregar Dados", conteudoCarregarDados());
        salvarDadosTab.setWidthFull();

        add(salvarDadosTab);
    }

    public VerticalLayout conteudoCarregarDados() {
        H1 title = new H1("Carregar dados de arquivo CSV");

        ComboBox<String> campoNomeArquivoOrigem = new ComboBox<>(
                "Nome do arquivo (sem extensão), a ser carregado");
        campoNomeArquivoOrigem.setAllowCustomValue(true);
        campoNomeArquivoOrigem.addCustomValueSetListener(e -> {
            String customValue = e.getDetail();
            this.campoTipoDadoItens.add(customValue);
            campoNomeArquivoOrigem.setItems(campoTipoDadoItens);
            campoNomeArquivoOrigem.setValue(customValue);
        });
        campoNomeArquivoOrigem.setItems(campoTipoDadoItens);
        campoNomeArquivoOrigem.setRequired(true);
        campoNomeArquivoOrigem.getStyle().set("--vaadin-combo-box-overlay-width", "350px");

        ComboBox<String> campoBancoDestino = new ComboBox<>("Banco de dados onde os dados serão carregados");
        campoBancoDestino.setItems("Clientes", "Formas de Pagamento", "Jogos", "Contratos");
        campoBancoDestino.setRequired(true);

        Button btnCarregarDados = new Button("Carregar Dados");

        btnCarregarDados.addClickListener(event -> {
            boolean carregouComSucesso = this.acmeSpiele.carregarDadosDeArquivo(campoNomeArquivoOrigem.getValue(),
                    campoBancoDestino.getValue());

            if (!carregouComSucesso) {
                Notification erro = Notification.show("Erro ao tentar carregar os arquivos.");
                erro.addThemeVariants(NotificationVariant.ERROR);
                return;
            }

            Notification sucesso = Notification.show("Dados carregados com sucesso do arquivo!");
            sucesso.addThemeVariants(NotificationVariant.SUCCESS);
        });

        VerticalLayout layout = new VerticalLayout();
        layout.add(title, campoNomeArquivoOrigem, campoBancoDestino, btnCarregarDados);

        return layout;
    }

    public VerticalLayout conteudoSalvarDados() {
        H1 title = new H1("Salvar dados do banco em arquivo CSV");

        TextField campoNomeArquivo = new TextField("Nome do arquivo (sem extensão)");
        campoNomeArquivo.setRequired(true);

        Button btnSalvarDados = new Button("Salvar Dados");

        btnSalvarDados.addClickListener(event -> {
            boolean salvouComSucesso = this.acmeSpiele.salvarDadosEmArquivo(campoNomeArquivo.getValue());

            if (!salvouComSucesso) {
                Notification erro = Notification.show("Erro ao tentar salvar os arquivos.");
                erro.addThemeVariants(NotificationVariant.ERROR);
                return;
            }

            Notification sucesso = Notification.show("Dados salvos com sucesso no arquivo!");
            sucesso.addThemeVariants(NotificationVariant.SUCCESS);
        });

        VerticalLayout layout = new VerticalLayout();
        layout.add(title, campoNomeArquivo, btnSalvarDados);

        return layout;
    }
}
