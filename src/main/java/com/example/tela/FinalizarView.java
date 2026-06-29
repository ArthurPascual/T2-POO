package com.example.tela;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.Unit;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Paragraph;

@Route(value = "finalizar")
@PageTitle("ACME Spiele")
@Menu(order = 20, icon = "vaadin:home", title = "Finalizar")

class FinalizarView extends VerticalLayout {
    FinalizarView() {
        Dialog dialogFinalizar = new Dialog();
        dialogFinalizar.setHeaderTitle("Finalizar sistema");
        Button botaoAbrirDialog = new Button("Finalizar sistema", e -> dialogFinalizar.open());

        Paragraph textDialog1 = new Paragraph(
                "Tem certeza que deseja finalizar o sistema? A aba ou navegador será fechada.");
        textDialog1.getStyle().set("margin", "8px");
        Paragraph textDialog2 = new Paragraph(
                "Caso continue aberto, é por causa de uma proteção do próprio navegador.");
        textDialog2.getStyle().set("margin", "8px");
        VerticalLayout textDialog = new VerticalLayout(textDialog1, textDialog2);
        textDialog.setSpacing(0, Unit.PIXELS);
        dialogFinalizar.add(textDialog);

        Button botaoCancelarFecharDialog = new Button("Cancelar", e -> dialogFinalizar.close());
        botaoCancelarFecharDialog.addThemeVariants(ButtonVariant.TERTIARY);

        Button botaoFinalizarSistema = new Button("Finalizar sistema", e -> {
            UI.getCurrent().getPage().executeJs("window.close();");
        });
        botaoFinalizarSistema.addThemeVariants(ButtonVariant.PRIMARY,
                ButtonVariant.ERROR);
        botaoFinalizarSistema.getStyle().set("margin-left", "auto");

        dialogFinalizar.getFooter().add(botaoCancelarFecharDialog, botaoFinalizarSistema);
        dialogFinalizar.setCloseOnEsc(true);
        dialogFinalizar.setWidth("400px");
        add(dialogFinalizar, botaoAbrirDialog);
    }
}
