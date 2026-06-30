package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.Cliente;
import dados.Corporativo;

@Route(value = "relatorio-clientes")
@PageTitle("Relatório de clientes")
@Menu(order = 0, icon = "vaadin:line-bar-chart", title = "Relatório de clientes")

class RelatorioClientesView extends VerticalLayout {
    private ACMESpiele acmeSpiele;

    RelatorioClientesView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 titulo = new H1("Relatório de clientes");
        add(titulo);

        Grid<Cliente> gridClientes = new Grid<>(Cliente.class, false);
        gridClientes.addColumn((Cliente cliente) -> cliente.getNumero()).setHeader("Número");
        gridClientes.addColumn((Cliente cliente) -> cliente.getNome()).setHeader("Nome");
        gridClientes.addColumn((Cliente cliente) -> cliente.getEmail()).setHeader("Email");
        gridClientes.addColumn((Cliente cliente) -> cliente.getDocumento()).setHeader("CPF/CNPJ");
        gridClientes.addColumn((Cliente cliente) -> {
            if (cliente instanceof Corporativo) {
                return ((Corporativo) cliente).getNomeFantasia();
            }

            return "";
        }).setHeader("Nome Fantasia");

        gridClientes.setEmptyStateText(
                "Você ainda não possui contratos cadastrados. Cadastre um contrato para poder visualizar o relatório.");

        gridClientes.setItems(this.acmeSpiele.getClientes());
        add(gridClientes);
    }
}
