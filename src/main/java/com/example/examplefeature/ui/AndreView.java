package com.example.examplefeature.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "andre")
@PageTitle("André")
@Menu(order = 1, icon = "icons/clipboard-check.svg", title = "André")

class AndreView extends VerticalLayout {
    AndreView() {
        Button button = new Button("Click me", event -> Notification.show("Hello, Vaadin!"));
        add(button);
    }
}
