package com.example.ui;


import com.example.models.Pago;
import com.example.models.Tercero;
import com.example.service.PagoService;
import com.example.service.TerceroService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("/pagos")
public class PagoView extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	PagoService pagoService;
	TerceroService terceroService;
	Grid<Pago> grid;

	public PagoView(PagoService pagoService, TerceroService terceroService) {

		this.pagoService = pagoService;
		this.terceroService = terceroService;

		add(new H1("Pagina de Pagos"));

		grid = new Grid<>(Pago.class, false);
		grid.addColumn(Pago::getId_pago).setHeader("ID").setSortable(true);
		grid.addColumn(Pago::getFecha).setHeader("Fecha").setSortable(true);
		grid.addColumn(Pago::getMonto).setHeader("Monto").setSortable(true);
		grid.addColumn(Pago::getModo).setHeader("Modo").setSortable(true);
		grid.addColumn(Pago -> Pago.getTercero().getNombre()).setHeader("Proveedor").setSortable(true);

		grid.setItems(pagoService.verTodos());
		Button btnAgregarPago = new Button("Agregar Pago", e -> abrirDialogoAgregarPago());

		Button btnModificarPago = new Button("Modificar Pago", e -> {
			Pago seleccionado = grid.asSingleSelect().getValue();

			if (seleccionado != null) {
				modificarPago(seleccionado);
			}
		});

		Button btnEliminarPago = new Button("Eliminar Pago", e -> {
			Pago seleccionado = grid.asSingleSelect().getValue();
			if (seleccionado != null) {
				pagoService.eliminar(seleccionado.getId_pago());
				actualizarGrilla();
			}
		});

		add(grid, btnAgregarPago, btnModificarPago,btnEliminarPago);
	}

	private void abrirDialogoAgregarPago() {
		Dialog dialog = new Dialog();

		DatePicker fecha = new DatePicker("Fecha");
		NumberField monto = new NumberField("Monto");
		TextField modo = new TextField("Modo");
		ComboBox<Tercero> tercero = new ComboBox<>("Seleccione Proveedor");

		tercero.setItems(terceroService.verTodos());
		tercero.setItemLabelGenerator(Tercero::getNombre);

		Button btnGuardar = new Button("Guardar", e -> {
			Pago pago = new Pago();
			pago.setFecha(fecha.getValue());
			pago.setMonto(monto.getValue());
			pago.setModo(modo.getValue());
			pago.setTercero(tercero.getValue());
			pagoService.crear(pago);
			actualizarGrilla();
			dialog.close();

		});

		Button btnCancelar = new Button("Cancelar", e -> dialog.close());

		HorizontalLayout botones = new HorizontalLayout(btnGuardar, btnCancelar);

		VerticalLayout contenido = new VerticalLayout(fecha, monto, modo, tercero, botones);

		dialog.add(contenido);
		dialog.open();

	}

	private void actualizarGrilla() {
		grid.setItems(pagoService.verTodos());
	}

	private void modificarPago(Pago pago) {

		Dialog dialog = new Dialog();

		IntegerField id=new IntegerField("ID");
		DatePicker fecha = new DatePicker("Fecha");
		NumberField monto = new NumberField("Monto");
		TextField modo = new TextField("Modo");
		ComboBox<Tercero> tercero = new ComboBox<>("Seleccione Proveedor");

		tercero.setItems(terceroService.verTodos());
		tercero.setItemLabelGenerator(Tercero::getNombre);

		id.setValue(pago.getId_pago() != null ? pago.getId_pago().intValue() : null);
		fecha.setValue(pago.getFecha());
		monto.setValue(pago.getMonto());
		modo.setValue(pago.getModo());
		tercero.setValue(pago.getTercero());

		Button btnGuardar = new Button("Guardar", e -> {
			Pago pago1 = new Pago();
			pago1.setId_pago(id.getValue() != null ? id.getValue().longValue() : null);
			pago1.setFecha(fecha.getValue());
			pago1.setMonto(monto.getValue());
			pago1.setModo(modo.getValue());
			pago1.setTercero(tercero.getValue());
			pagoService.actualizar(pago1.getId_pago(), pago1);
			actualizarGrilla();
			dialog.close();
		});

		Button btnCerrar = new Button("Cerrar", e -> dialog.close());

		HorizontalLayout botones = new HorizontalLayout(btnGuardar, btnCerrar);
		VerticalLayout contenido = new VerticalLayout(fecha, monto, modo, tercero, botones);
		dialog.add(contenido);
		dialog.open();

	}

}
