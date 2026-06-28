package com.example.tela;

import com.vaadin.flow.router.Menu;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.Cliente;

@Route(value = "cadastrar-contrato")
@PageTitle("Cadastrar contrato")
@Menu(order = 0, icon = "vaadin:file-text", title = "Cadastrar contrato")

class CadastrarContratoView extends VerticalLayout {
    private ACMESpiele acmeSpiele;

    CadastrarContratoView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        Grid<Cliente> gridClientes = new Grid<>(Cliente.class, false);
        gridClientes.addColumn((Cliente cliente) -> cliente.getNumero()).setHeader("Número");
        gridClientes.addColumn((Cliente cliente) -> cliente.getNome()).setHeader("Nome");
        gridClientes.addColumn((Cliente cliente) -> cliente.getEmail()).setHeader("Email");

        gridClientes.setItems(this.acmeSpiele.getClientes());

        gridClientes.setEmptyStateText(
                "Você ainda não possui clientes cadastrados. Cadastre um cliente para poder cadastrar um contrato.");
        add(gridClientes);
    }
}
