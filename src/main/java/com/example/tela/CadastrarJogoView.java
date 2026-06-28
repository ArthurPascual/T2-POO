package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.copilot.shaded.checkerframework.checker.units.qual.A;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.Categoria;


@Route(value = "cadastrar-jogo")
@PageTitle("Cadastrar jogo")
@Menu(order = 0, icon = "vaadin:gamepad", title = "Cadastrar jogo")

class CadastrarJogoView extends VerticalLayout {
  private ACMESpiele acmeSpiele;

  CadastrarJogoView(ACMESpiele acmeSpiele) {
    this.acmeSpiele = acmeSpiele;

    TextField txtCodigo = new TextField("Código do Jogo");
    TextField txtNome = new TextField("Nome do Jogo");
    TextField txtAno = new TextField("Ano do Jogo");
    TextField txtValorDiario = new TextField("Valor Diário do Jogo");
    
    ComboBox<Categoria> comboCategoria = new ComboBox<>("Categoria");
    comboCategoria.setItems(Categoria.values());

    Button btnCadastrarJogo = new Button("Cadastrar Jogo");

    add(txtCodigo, txtNome, txtAno, txtValorDiario, comboCategoria, btnCadastrarJogo);
    btnCadastrarJogo.addClickListener(event -> {
      try{

        if(comboCategoria.getValue() == null){
          Notification notificationError = Notification.show("Aviso: Selecione uma Categoria de Jogo");
          notificationError.addThemeVariants(NotificationVariant.ERROR);
          return;
        }
        
        int codigo = Integer.parseInt(txtCodigo.getValue());
        String nome = txtNome.getValue();
        int ano = Integer.parseInt(txtAno.getValue());
        double valorDiario = Double.parseDouble(txtValorDiario.getValue());
        Categoria categoria = comboCategoria.getValue();

        boolean jogoCadastradoComSucesso = this.acmeSpiele.cadastrarJogo(codigo, nome, ano, valorDiario, categoria);

        if(jogoCadastradoComSucesso){
          
          txtCodigo.clear();
          txtNome.clear();
          txtAno.clear();
          txtValorDiario.clear();
          comboCategoria.clear();

        } else {
          Notification.show("Erro: Já existe um jogo com o código " + codigo);
        }

        Notification notificationSuccess = Notification.show("Jogo cadastrado com sucesso!");
        notificationSuccess.addThemeVariants(NotificationVariant.SUCCESS);

      } catch (NumberFormatException e) {
        Notification notificationError = Notification.show("Erro: Os campos Código, Ano e Valor devem conter apenas números.");
        notificationError.addThemeVariants(NotificationVariant.ERROR);
      }
    });
  }
}
