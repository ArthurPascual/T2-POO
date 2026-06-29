package com.example;

import app.ACMESpiele;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.vaadin.flow.theme.aura.Aura;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.component.page.Push;

@SpringBootApplication(scanBasePackages = { "com.example", "app" })
@StyleSheet(Aura.STYLESHEET)
@StyleSheet("styles.css") // Your custom styles
@Push
public class Main implements AppShellConfigurator {

    public static void main(String[] args) {
        ApplicationContext contexto = SpringApplication.run(Main.class, args);
        ACMESpiele sistema = contexto.getBean(ACMESpiele.class);
        sistema.inicializar();
    }
}
