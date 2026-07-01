package com.example.tela;

import java.util.List;

import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import app.ACMESpiele;
import dados.Cliente;
import dados.Contrato;
import dados.Jogo;

@Route(value = "consultar-maior")
@PageTitle("Consultar maior")
@Menu(order = 0, icon = "vaadin:angle-double-up", title = "Consultar maiores")

class ConsultarMaiorView extends VerticalLayout {
    private ACMESpiele acmeSpiele;

    ConsultarMaiorView(ACMESpiele acmeSpiele) {
        this.acmeSpiele = acmeSpiele;

        renderJogosMaiorValorDiario();
        renderContratoMaiorValorFinal();
        renderClientesMaiorMontanteContratos();
    }

    private void renderClientesMaiorMontanteContratos() {
        H2 title = new H2("Cliente com Maior Montante em Contratos");
        add(title);

        List<Cliente> clientesMaiorMontanteContratos = this.acmeSpiele.getClientesMaiorMontanteContratos();

        if (clientesMaiorMontanteContratos.isEmpty()) {
            Text message = new Text("Nenhum cliente cadastrado.");
            add(message);
            return;
        }

        for (Cliente cliente : clientesMaiorMontanteContratos) {
            Hr separator = new Hr();
            separator.getStyle().set("background-color", "gray");
            separator.getStyle().set("width", "100%");
            separator.getStyle().set("height", "1px");
            Paragraph mensagemNumero = new Paragraph("Número: " + cliente.getNumero());
            mensagemNumero.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemNome = new Paragraph("Nome: " + cliente.getNome());
            mensagemNome.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemEmail = new Paragraph("Email: " + cliente.getEmail());
            mensagemEmail.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemMontanteContratos = new Paragraph(
                    "Montante em Contratos: R$ " + String.format("%.2f", cliente.getMontanteContratos()));
            mensagemMontanteContratos.getStyle().set("margin", "0 0 0.5rem");
            add(mensagemNumero, mensagemNome, mensagemEmail, mensagemMontanteContratos, separator);
        }
    }

    private void renderContratoMaiorValorFinal() {
        H2 title = new H2("Contrato com Maior Valor Final");
        add(title);

        List<Contrato> contratosMaiorValorFinal = this.acmeSpiele.getContratosMaiorValorFinal();

        if (contratosMaiorValorFinal.isEmpty()) {
            Text message = new Text("Nenhum contrato cadastrado.");
            add(message);
            return;
        }

        for (Contrato contrato : contratosMaiorValorFinal) {
            Hr separator = new Hr();
            separator.getStyle().set("background-color", "gray");
            separator.getStyle().set("width", "100%");
            separator.getStyle().set("height", "1px");
            Paragraph mensagemId = new Paragraph("ID: " + contrato.getId());
            mensagemId.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemDataInicio = new Paragraph("Data de início: " + contrato.getData());
            mensagemDataInicio.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemPeriodo = new Paragraph("Período: " + contrato.getPeriodo());
            mensagemPeriodo.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemCliente = new Paragraph("Cliente: " + contrato.getCliente().getNome());
            mensagemCliente.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemJogo = new Paragraph("Jogo: " + contrato.getJogo().getNome());
            mensagemJogo.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemValorFinal = new Paragraph(
                    "Valor Final: R$ " + String.format("%.2f", contrato.calculaValorFinal()));
            mensagemValorFinal.getStyle().set("margin", "0 0 0.5rem");
            add(mensagemId, mensagemCliente, mensagemJogo, mensagemValorFinal, separator);
        }
    }

    private void renderJogosMaiorValorDiario() {
        H2 title = new H2("Jogo com Maior Valor Diário");
        add(title);

        List<Jogo> jogosMaiorValorDiario = this.acmeSpiele.getJogosMaiorValorDiario();

        if (jogosMaiorValorDiario.isEmpty()) {
            Text message = new Text("Nenhum jogo cadastrado.");
            add(message);
            return;
        }

        for (Jogo jogo : jogosMaiorValorDiario) {
            Hr separator = new Hr();
            separator.getStyle().set("background-color", "gray");
            separator.getStyle().set("width", "100%");
            separator.getStyle().set("height", "1px");
            Paragraph mensagemCodigo = new Paragraph("Código: " + jogo.getCodigo());
            mensagemCodigo.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemNome = new Paragraph("Nome: " + jogo.getNome());
            mensagemNome.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemAno = new Paragraph("Ano: " + jogo.getAno());
            mensagemAno.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemValorDiario = new Paragraph(
                    "Valor Diário: R$ " + String.format("%.2f", jogo.getValorDiario()));
            mensagemValorDiario.getStyle().set("margin", "0 0 0.5rem");
            Paragraph mensagemCategoria = new Paragraph("Categoria: " + jogo.getCategoria().name());
            mensagemCategoria.getStyle().set("margin", "0 0 0.5rem");
            add(mensagemCodigo, mensagemNome, mensagemAno, mensagemValorDiario, mensagemCategoria, separator);
        }
    }
}
