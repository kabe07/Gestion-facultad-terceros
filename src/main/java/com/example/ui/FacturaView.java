package com.example.ui;

import java.util.ArrayList;
import java.util.List;

import com.example.models.Factura;
import com.example.models.ItemFactura;
import com.example.models.Tercero;
import com.example.service.FacturaService;
import com.example.service.ItemFacturaService;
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

@Route("facturas")
public class FacturaView extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	public final FacturaService facturaService;
	public final ItemFacturaService itemFacturaService;
	public final TerceroService terceroService;

	Grid<Factura> grid;

	public FacturaView(FacturaService facturaService, ItemFacturaService itemFacturaService, TerceroService terceroService) {
		this.facturaService = facturaService;
		this.itemFacturaService=itemFacturaService;
		this.terceroService=terceroService;
		
		add(new H1("Facturas emitidas:"));

		grid = new Grid<>(Factura.class, false);
		grid.addColumn(Factura::getId).setHeader("Id").setSortable(true);
		grid.addColumn(Factura::getFecha).setHeader("Fecha").setSortable(true);
		grid.addColumn(Factura::getNumero).setHeader("Numero Factura").setSortable(true);
		grid.addColumn(factura -> factura.getTercero() != null ? factura.getTercero().getNombre() : "Sin proveedor")
				.setHeader("Proveedor");
		grid.addColumn(factura -> factura.getItems() != null ? factura.getItems().size() : 0)
				.setHeader("Cantidad de items");

		grid.setItems(facturaService.verTodas());

		
		Button btnVerItems= new Button("Ver Items", e->{
			Factura seleccionada = grid.asSingleSelect().getValue();
			if(seleccionada!=null) {
				verItems(seleccionada);
			}
		});
		Button btnCrearFactura=new Button("Nueva Factura",e-> abrirDialogoCrear());//Agregar metodo que cree una nueva factura
		Button btnModificarFactura=new Button("Modificar Factura",e->{
			Factura seleccionada=grid.asSingleSelect().getValue();
			if(seleccionada!=null) {
				actualizarFacturas(seleccionada);
			}
		});
		Button btnEliminarFactura= new Button("Eliminar Factura",e->{
			Factura seleccionada=grid.asSingleSelect().getValue();
			if(seleccionada!=null) {
				facturaService.eliminar(seleccionada.getId());
				actualizarGrilla();
			}
		});
		HorizontalLayout botones=new HorizontalLayout(btnVerItems, btnCrearFactura,btnModificarFactura, btnEliminarFactura);
		add(grid, botones);
	}
	
	private void verItems(Factura factura) {
		Dialog dialog= new Dialog();
		
		Grid<ItemFactura> grid= new Grid<>(ItemFactura.class, false);
		grid.addColumn(ItemFactura::getId_item).setHeader("Id").setSortable(true);
		grid.addColumn(ItemFactura::getDetalle).setHeader("Detalle").setSortable(true);
		grid.addColumn(ItemFactura::getCantidad).setHeader("Cantidad").setSortable(true);
		grid.addColumn(ItemFactura::getMonto).setHeader("Monto").setSortable(true);
		
		
		grid.setItems(itemFacturaService.verTodos(factura));
		
		Button btnCerrar=new Button("Cerrar", e-> dialog.close());
		dialog.add(grid, btnCerrar);
		dialog.open();
	}
	
	private void actualizarGrilla() {
		grid.setItems(facturaService.verTodas());
	}
	
	private void abrirDialogoCrear() {
		Dialog dialog=new Dialog();
		List<ItemFactura> itemsTemporales=new ArrayList<>();
		DatePicker fecha = new DatePicker("Fecha de factura");
		IntegerField numeroFactura=new IntegerField("Numero de Factura");
		ComboBox<Tercero> tercero=new ComboBox<>("Proveedor");
		Grid<ItemFactura> grid=new Grid<>(ItemFactura.class, false);
		grid.addColumn(ItemFactura::getId_item).setHeader("Id");
		grid.addColumn(ItemFactura::getDetalle).setHeader("Detalle");
		grid.addColumn(ItemFactura::getCantidad).setHeader("Cantidad");
		grid.addColumn(ItemFactura::getMonto).setHeader("Monto");
		
		
		Button btnAgregarItems=new Button("Agregar Items", e-> agregarItems(itemsTemporales, grid));
		
		tercero.setItems(terceroService.verTodos());
		tercero.setItemLabelGenerator(Tercero::getNombre);
		Button btnAgregarFactura=new Button("Generar Factura", e->{
			Factura factura= new Factura();
			factura.setFecha(fecha.getValue());
			factura.setNumero(numeroFactura.getValue());
			factura.setTercero(tercero.getValue());
			for (ItemFactura item : itemsTemporales) {
			    item.setFactura(factura);
			}
			factura.setItems(itemsTemporales);
			facturaService.crear(factura);
			actualizarGrilla();
			dialog.close();
		});
		Button btnCerrar=new Button("Cerrar",e-> dialog.close());
		HorizontalLayout botones=new HorizontalLayout(btnAgregarFactura, btnCerrar);
		VerticalLayout contenido=new VerticalLayout(fecha,numeroFactura,tercero,grid,btnAgregarItems,botones);
		dialog.add(contenido);
		dialog.open();
	}
	
	private void agregarItems(List<ItemFactura> items, Grid<ItemFactura> grid) {
		Dialog dialog= new Dialog();
		
		TextField detalle=new TextField("Detalle");
		NumberField cantidad=new NumberField("Cantidad");
		NumberField monto=new NumberField("Monto");
		
		Button btnAgregar=new Button("Agregar Item",e->{
			ItemFactura item=new ItemFactura();
			item.setDetalle(detalle.getValue());
			item.setCantidad(cantidad.getValue());
			item.setMonto(monto.getValue());
			items.add(item);
			grid.setItems(items);
			dialog.close();
		});
		Button btnEliminar=new Button("Eliminar Item",e->{
			ItemFactura seleccionada=grid.asSingleSelect().getValue();
			if(seleccionada!=null) {
				eliminarItem(seleccionada);
			}
			
		});
		
		Button btnCerrar=new Button("Cerrar",e-> dialog.close());
		HorizontalLayout botones=new HorizontalLayout(btnAgregar,btnEliminar, btnCerrar);
		VerticalLayout contenido= new VerticalLayout(detalle, cantidad, monto, botones);
		dialog.add(contenido);
		dialog.open();
		
	}
	private void eliminarItem(ItemFactura item) {
		itemFacturaService.eliminar(item.getId_item());
		actualizarGrilla();
	}
	private void actualizarFacturas(Factura factura) {
		
		Dialog dialog=new Dialog();
		DatePicker fecha = new DatePicker("Fecha de factura");
		IntegerField numeroFactura=new IntegerField("Numero de Factura");
		ComboBox<Tercero> tercero=new ComboBox<>("Proveedor");
		Grid<ItemFactura> grid=new Grid<>(ItemFactura.class, false);
		grid.addColumn(ItemFactura::getId_item).setHeader("Id");
		grid.addColumn(ItemFactura::getDetalle).setHeader("Detalle");
		grid.addColumn(ItemFactura::getCantidad).setHeader("Cantidad");
		grid.addColumn(ItemFactura::getMonto).setHeader("Monto");
		
		tercero.setItems(terceroService.verTodos());
		tercero.setItemLabelGenerator(Tercero::getNombre);
		
		fecha.setValue(factura.getFecha());
		numeroFactura.setValue(factura.getNumero());
		tercero.setValue(factura.getTercero());
		grid.setItems(factura.getItems());
		
		Button btnGuardar = new Button("Guardar", e -> {
			factura.setFecha(fecha.getValue());
			factura.setNumero(numeroFactura.getValue());
			factura.setTercero(tercero.getValue());
			facturaService.actualizar(factura.getId(), factura);
			actualizarGrilla();
			dialog.close();
		});
		
		Button btnCerrar=new Button("Cerrar",e-> dialog.close());
		
		HorizontalLayout botones=new HorizontalLayout(btnGuardar, btnCerrar );
		VerticalLayout contenido=new VerticalLayout(fecha, numeroFactura,tercero,grid,botones);
		dialog.add(contenido);
		dialog.open();
	}

}
