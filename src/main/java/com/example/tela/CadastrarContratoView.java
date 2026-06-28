package com.example.tela;

import com.vaadin.flow.router.Menu;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.Cliente;
import dados.Jogo;

@Route(value = "cadastrar-contrato")
@PageTitle("Cadastrar contrato")
@Menu(order = 0, icon = "vaadin:file-text", title = "Cadastrar contrato")

class CadastrarContratoView extends VerticalLayout {
    private ACMESpiele acmeSpiele;
    private Cliente clienteSelecionado;
    private Jogo jogoSelecionado;

    CadastrarContratoView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 titulo = new H1("Cadastrar contrato");
        add(titulo);

        renderGridClientes();
        renderGridJogos();
    }

    private void renderGridClientes() {
        H2 subtituloClientes = new H2("Selecione um cliente:");
        add(subtituloClientes);

        Grid<Cliente> gridClientes = new Grid<>(Cliente.class, false);
        gridClientes.addColumn((Cliente cliente) -> cliente.getNumero()).setHeader("Número");
        gridClientes.addColumn((Cliente cliente) -> cliente.getNome()).setHeader("Nome");
        gridClientes.addColumn((Cliente cliente) -> cliente.getEmail()).setHeader("Email");
        gridClientes.setItems(this.acmeSpiele.getClientes());
        gridClientes.setEmptyStateText(
                "Você ainda não possui clientes cadastrados. Cadastre um cliente para poder cadastrar um contrato.");
        gridClientes.addItemClickListener(event -> this.clienteSelecionado = event.getItem());
        add(gridClientes);
    }

    private void renderGridJogos() {
        H2 subtituloJogos = new H2("Selecione um jogo:");
        add(subtituloJogos);

        Grid<Jogo> gridJogos = new Grid<>(Jogo.class, false);
        gridJogos.addColumn((Jogo jogo) -> jogo.getCodigo()).setHeader("Código");
        gridJogos.addColumn((Jogo jogo) -> jogo.getNome()).setHeader("Nome");
        gridJogos.addColumn((Jogo jogo) -> jogo.getAno()).setHeader("Ano");
        gridJogos.addColumn((Jogo jogo) -> jogo.getValorDiario()).setHeader("Valor diário");
        gridJogos.setItems(this.acmeSpiele.getJogos());
        gridJogos.setEmptyStateText(
                "Você ainda não possui jogos cadastrados. Cadastre um jogo para poder cadastrar um contrato.");
        gridJogos.addItemClickListener(event -> this.jogoSelecionado = event.getItem());
        add(gridJogos);

    }
}
