package com.example.ui;





import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("") 
@PageTitle("Trabajo Practico Final") 
public class MainView extends VerticalLayout { 
	
	private static final long serialVersionUID = 1L;
	
    public MainView() {
        H1 titulo = new H1("Sistema de Gestión");

        Button btnFacultades = new Button("Facultades", e -> {
            getUI().ifPresent(ui -> ui.navigate("facultades"));
        });

        Button btnTerceros = new Button("Proveedores", e -> {
            getUI().ifPresent(ui -> ui.navigate("terceros"));
        });

        Button btnPagos = new Button("Pagos", e -> {
            getUI().ifPresent(ui -> ui.navigate("pagos"));
        });
        
        Button btnFacturas = new Button("Facturas", e -> {
            getUI().ifPresent(ui -> ui.navigate("facturas"));
        });

        add(titulo, btnFacultades, btnTerceros, btnPagos, btnFacturas);

        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setSizeFull();
    }
}