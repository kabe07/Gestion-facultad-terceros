package com.example.ui;

import com.example.models.Facultad;
import com.example.service.FacultadService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.Grid.MultiSortPriority;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("facultades")
public class FacultadView extends VerticalLayout {
	private static final long serialVersionUID = 1L;

	public final FacultadService facultadService;
	Grid<Facultad> grid;

	public FacultadView(FacultadService facultadService) {
		this.facultadService = facultadService;

		add(new H1("Página de Facultades"));
		add(new H2("Las Facultades son las siguientes:"));
		grid = new Grid<>(Facultad.class, false);
		grid.addColumn(Facultad::getId).setHeader("Id").setSortable(true);
		grid.addColumn(Facultad::getNombre).setHeader("Nombre").setSortable(true);
		grid.addColumn(Facultad::getCuit).setHeader("CUIT").setSortable(true);
		grid.addColumn(Facultad::getCorreo).setHeader("E-mail").setSortable(true);
		grid.addColumn(Facultad::getDireccion).setHeader("Dirección").setSortable(true);
		grid.addColumn(Facultad::getTelefonos).setHeader("Telefono").setSortable(true);
		grid.addColumn(Facultad::getSucursal).setHeader("Sucursal").setSortable(true);
		grid.addColumn(Facultad::getDefecto).setHeader("Defecto").setSortable(true);

		grid.setItems(facultadService.listarTodas());
		actualizarGrilla();

		Button btnAgregar = new Button("Agregar facultad", e -> abrirDialogoAgregar());
		Button btnModificar = new Button("Modificar facultad", e -> {
		    Facultad seleccionada = grid.asSingleSelect().getValue();

		    if (seleccionada != null) {
		        abrirDialogoModificar(seleccionada);
		    }
		grid.setMultiSort(true, MultiSortPriority.APPEND);
		
		
		});
		add(grid, btnAgregar,btnModificar);
	}

	private void actualizarGrilla() {
		grid.setItems(facultadService.listarTodas());
	}
    private void abrirDialogoAgregar() {
        Dialog dialog = new Dialog();

        TextField nombre = new TextField("Nombre");
        TextField cuit = new TextField("CUIT");
        TextField correo = new TextField("E-mail");
        TextField direccion = new TextField("Dirección");
        TextField telefonos = new TextField("Teléfono");
        IntegerField sucursal = new IntegerField("Sucursal");
        Checkbox defecto = new Checkbox("Defecto");

        Button btnGuardar = new Button("Guardar", e -> {
            Facultad facultad = new Facultad();

            facultad.setNombre(nombre.getValue());
            facultad.setCuit(cuit.getValue());
            facultad.setCorreo(correo.getValue());
            facultad.setDireccion(direccion.getValue());
            facultad.setTelefonos(telefonos.getValue());
            facultad.setSucursal(sucursal.getValue());
            facultad.setDefecto(defecto.getValue());

            facultadService.crear(facultad);

            actualizarGrilla();

            dialog.close();
        });

        Button btnCancelar = new Button("Cancelar", e -> {
            dialog.close();
        });

        HorizontalLayout botones = new HorizontalLayout(btnGuardar, btnCancelar);

        VerticalLayout contenido = new VerticalLayout(
                new H2("Agregar nueva facultad"),
                nombre,
                cuit,
                correo,
                direccion,
                telefonos,
                sucursal,
                defecto,
                botones
        );

        dialog.add(contenido);
        dialog.open();
    }
    private void abrirDialogoModificar(Facultad facultad) {
        Dialog dialog = new Dialog();

        TextField nombre = new TextField("Nombre");
        TextField cuit = new TextField("CUIT");
        TextField correo = new TextField("E-mail");
        TextField direccion = new TextField("Dirección");
        TextField telefonos = new TextField("Teléfono");
        IntegerField sucursal = new IntegerField("Sucursal");
        Checkbox defecto = new Checkbox("Defecto");

        nombre.setValue(facultad.getNombre() != null ? facultad.getNombre() : "");
        cuit.setValue(facultad.getCuit() != null ? facultad.getCuit() : "");
        correo.setValue(facultad.getCorreo() != null ? facultad.getCorreo() : "");
        direccion.setValue(facultad.getDireccion() != null ? facultad.getDireccion() : "");
        telefonos.setValue(facultad.getTelefonos() != null ? facultad.getTelefonos() : "");

        if (facultad.getSucursal() != null) {
            sucursal.setValue(facultad.getSucursal());
        }

        defecto.setValue(facultad.getDefecto());

        Button btnGuardar = new Button("Guardar cambios", e -> {
            facultad.setNombre(nombre.getValue());
            facultad.setCuit(cuit.getValue());
            facultad.setCorreo(correo.getValue());
            facultad.setDireccion(direccion.getValue());
            facultad.setTelefonos(telefonos.getValue());
            facultad.setSucursal(sucursal.getValue());
            facultad.setDefecto(defecto.getValue());

            facultadService.actualizar(facultad.getId(), facultad);

            actualizarGrilla();

            dialog.close();
        });

        Button btnCancelar = new Button("Cancelar", e -> {
            dialog.close();
        });

        HorizontalLayout botones = new HorizontalLayout(btnGuardar, btnCancelar);

        VerticalLayout contenido = new VerticalLayout(
                new H2("Modificar facultad"),
                nombre,
                cuit,
                correo,
                direccion,
                telefonos,
                sucursal,
                defecto,
                botones
        );

        dialog.add(contenido);
        dialog.open();
    }
}

