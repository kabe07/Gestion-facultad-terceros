package com.example.ui;


import com.example.models.Tercero;
import com.example.service.TerceroService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("terceros")
public class TerceroView extends VerticalLayout {
	private static final long serialVersionUID = 1L;

	public final TerceroService terceroService;
	Grid<Tercero> grid;

	public TerceroView(TerceroService terceroService) {

		this.terceroService = terceroService;

		add(new H1("Pagina de Proveedores"));
		add(new H2("Lista de proveedores"));

		grid = new Grid<Tercero>(Tercero.class, false);
		grid.addColumn(Tercero::getId).setHeader("Id").setSortable(true);
		grid.addColumn(Tercero::getNombre).setHeader("Nombre").setSortable(true);
		grid.addColumn(Tercero::getCuit).setHeader("CUIT").setSortable(true);
		grid.addColumn(Tercero::getDireccion).setHeader("Direccion").setSortable(true);
		grid.addColumn(Tercero::getLocalidad).setHeader("Localidad").setSortable(true);
		grid.addColumn(Tercero::getProvincia).setHeader("Provincia").setSortable(true);
		grid.addColumn(Tercero::getSitiva).setHeader("Situacion frente al IVA").setSortable(true);
		grid.addColumn(Tercero::getTelefonos).setHeader("Telefonos").setSortable(true);
		grid.addColumn(Tercero::getTipo_saldo).setHeader("Tipo de Saldo").setSortable(true);
		grid.addColumn(Tercero::getSaldo_apertura).setHeader("Saldo de Apertura").setSortable(true);

		grid.setItems(terceroService.verTodos());

		Button btnAgregar = new Button("Agregar Tercero", e -> abrirDialogoAgregar());
		Button btnModificar= new Button("Modificar proveedor", e -> {
		    Tercero seleccionado = grid.asSingleSelect().getValue();

		    if (seleccionado != null) {
		        modificarTercero(seleccionado);
		    }});
		Button btnEliminar= new Button("Eliminar Provedor", e->{
			Tercero seleccionado=grid.asSingleSelect().getValue();
			if(seleccionado !=null) {
				eliminarProveedor(seleccionado);
			}
		});

		add(grid, btnAgregar, btnModificar, btnEliminar);
	}

	private void actualizarGrilla() {
		grid.setItems(terceroService.verTodos());
	}
	private void eliminarProveedor(Tercero tercero) {
		terceroService.eliminar(tercero.getId());
		actualizarGrilla();
	}

	private void abrirDialogoAgregar() {
		Dialog dialog = new Dialog();

		TextField nombre = new TextField("Nombre");
		TextField cuit = new TextField("CUIT");
		TextField direccion = new TextField("Dirección");
		TextField localidad = new TextField("Localidad");
		TextField provincia = new TextField("Provincia");
		TextField sitiva = new TextField("Situacion IVA");
		TextField telefonos = new TextField("Teléfono");
		TextField tipo_saldo = new TextField("Tipo de Saldo");
		NumberField saldo_apertura = new NumberField("Saldo de Apertura");

		Button btnGuardar = new Button("Guardar", e -> {
			Tercero tercero = new Tercero();

			tercero.setNombre(nombre.getValue());
			tercero.setCuit(cuit.getValue());
			tercero.setDireccion(direccion.getValue());
			tercero.setLocalidad(localidad.getValue());
			tercero.setProvincia(provincia.getValue());
			tercero.setSitiva(sitiva.getValue());
			tercero.setTelefonos(telefonos.getValue());
			tercero.setTipo_saldo(tipo_saldo.getValue());
			tercero.setSaldo_apertura(saldo_apertura.getValue());

			
					
			terceroService.crear(tercero);
			
			
			actualizarGrilla();

			dialog.close();
		});

		Button btnCancelar = new Button("Cancelar", e -> {
			dialog.close();
		});
		HorizontalLayout botones = new HorizontalLayout(btnGuardar, btnCancelar);

		VerticalLayout contenido = new VerticalLayout(new H2("Agregar Proveedor"), nombre, cuit, direccion, localidad,
				provincia, sitiva, telefonos, tipo_saldo, saldo_apertura, botones);
		dialog.add(contenido);
		dialog.open();
	}

	private void modificarTercero(Tercero tercero) {
		Dialog dialog = new Dialog();

		TextField nombre = new TextField("Nombre");
		TextField cuit = new TextField("CUIT");
		TextField direccion = new TextField("E-mail");
		TextField localidad = new TextField("Dirección");
		TextField provincia = new TextField("Teléfono");
		TextField sitiva = new TextField("Teléfono");
		TextField telefonos = new TextField("Teléfono");
		TextField tipo_saldo = new TextField("Teléfono");
		NumberField saldo_apertura = new NumberField("Teléfono");

		nombre.setValue(tercero.getNombre() != null ? tercero.getNombre() : "");
		cuit.setValue(tercero.getCuit() != null ? tercero.getCuit() : "");
		direccion.setValue(tercero.getDireccion() != null ? tercero.getDireccion() : "");
		localidad.setValue(tercero.getLocalidad() != null ? tercero.getLocalidad() : "");
		provincia.setValue(tercero.getProvincia() != null ? tercero.getProvincia() : "");
		sitiva.setValue(tercero.getSitiva() != null ? tercero.getSitiva() : "");
		telefonos.setValue(tercero.getTelefonos() != null ? tercero.getTelefonos() : "");
		tipo_saldo.setValue(tercero.getTipo_saldo() != null ? tercero.getTipo_saldo() : "");
		saldo_apertura.setValue(tercero.getSaldo_apertura() != null ? tercero.getSaldo_apertura() : 0.0);

		Button btnGuardar = new Button("Guardar", e -> {

			tercero.setNombre(nombre.getValue());
			tercero.setCuit(cuit.getValue());
			tercero.setDireccion(direccion.getValue());
			tercero.setLocalidad(localidad.getValue());
			tercero.setProvincia(provincia.getValue());
			tercero.setSitiva(sitiva.getValue());
			tercero.setTelefonos(telefonos.getValue());
			tercero.setTipo_saldo(tipo_saldo.getValue());
			tercero.setSaldo_apertura(saldo_apertura.getValue());

			terceroService.actualizar(tercero.getId(), tercero);

			actualizarGrilla();
			dialog.close();
		});
		Button btnCancelar = new Button("Cancelar", e -> {
			dialog.close();
		});
		HorizontalLayout botones = new HorizontalLayout(btnGuardar, btnCancelar);

		VerticalLayout contenido = new VerticalLayout(nombre, cuit, direccion, localidad, provincia, sitiva, telefonos,
				tipo_saldo, saldo_apertura, botones);
		dialog.add(contenido);
		dialog.open();
	}

}
