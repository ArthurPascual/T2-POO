package com.example.tela;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.Cliente;

@Route(value = "cadastrar-forma-pagamento")
@PageTitle("Cadastrar forma de pagamento")
@Menu(order = 0, icon = "vaadin:credit-card", title = "Cadastrar forma de pagamento")
class CadastrarFormaPagamentoView extends VerticalLayout {
    
    private ACMESpiele acmeSpiele;

    CadastrarFormaPagamentoView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        H1 title = new H1("Cadastrar forma de pagamento");
        add(title);

        // Grid de clientes de tipo <Cliente>
        Grid<Cliente> gridClientes = new Grid<>(Cliente.class, false);
        gridClientes.addColumn(Cliente::getNumero).setHeader("Número");
        gridClientes.addColumn(Cliente::getNome).setHeader("Nome");
        gridClientes.addColumn(Cliente::getEmail).setHeader("Email");
        
        // Alimenta a grid chamando o método centralizado da classe App (ACMESpiele)
        gridClientes.setItems(acmeSpiele.listarTodosClientes());
        
        gridClientes.setSelectionMode(Grid.SelectionMode.SINGLE);
        
        add(gridClientes);
    }
}