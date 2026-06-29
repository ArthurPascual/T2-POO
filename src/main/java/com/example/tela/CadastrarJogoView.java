package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.copilot.shaded.checkerframework.checker.units.qual.A;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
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
    IntegerField txtAno = new IntegerField("Ano do Jogo");
    NumberField txtValorDiario = new NumberField("Valor Diário do Jogo");

    ComboBox<Categoria> comboCategoria = new ComboBox<>("Categoria");
    comboCategoria.setItems(Categoria.values());

    Button btnCadastrarJogo = new Button("Cadastrar Jogo");

    Button btnSalvarDados = new Button("Salvar Todos os Dados");

    add(txtCodigo, txtNome, txtAno, txtValorDiario, comboCategoria, btnCadastrarJogo, btnSalvarDados);
    btnCadastrarJogo.addClickListener(event -> {
      

      if(comboCategoria.getValue() == null){
      Notification notificationError = Notification.show("Aviso: Selecione uma Categoria de Jogo");
      notificationError.addThemeVariants(NotificationVariant.ERROR);
        return;
      }
        
      int codigo = Integer.parseInt(txtCodigo.getValue());
      String nome = txtNome.getValue();
      int ano = txtAno.getValue();
      double valorDiario = txtValorDiario.getValue();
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
      
    });


    btnSalvarDados.addClickListener(event -> {
        // Dispara o método na classe principal
        boolean salvouComSucesso = this.acmeSpiele.salvarDadosJogosEmArquivo();
        
        if (salvouComSucesso) {
            Notification sucesso = Notification.show("Dados salvos com sucesso no arquivo!");
            sucesso.addThemeVariants(NotificationVariant.SUCCESS);
        } else {
            Notification erro = Notification.show("Erro ao tentar salvar os arquivos.");
            erro.addThemeVariants(NotificationVariant.ERROR);
        }
    });
  }
}
