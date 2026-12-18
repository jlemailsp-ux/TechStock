
package com.techstock.controller;

// Importaciones de Java
import java.util.Optional;

// Importaciones de Spring MVC
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.techstock.model.Producto;
import com.techstock.service.ProductoService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

/**
 * ========================================================== CLASE:
 * ProductoController PROYECTO: TechStock
 *
 * DESCRIPCION: Controlador encargado de gestionar las peticiones web
 * relacionadas con los productos del inventario.
 *
 * Se comunica con ProductoService para realizar las operaciones CRUD y utiliza
 * Thymeleaf para mostrar las paginas HTML.
 * ==========================================================
 */

@Controller
public class ProductoController {

	// Servicio encargado de gestionar los productos
	private final ProductoService productoService;

	/**
	 * Constructor con inyeccion de dependencias. Spring proporciona automaticamente
	 * ProductoService.
	 */
	public ProductoController(ProductoService productoService) {
		this.productoService = productoService;
	}

	// ------------------------------------------------------
	// 1. LISTAR PRODUCTOS
	// ------------------------------------------------------

	/**
	 * Muestra el listado de todos los productos.
	 *
	 * URL: /productos Vista: productos/listado.html
	 */

	@GetMapping("/productos")
	public String listarProductos(@RequestParam(name = "buscar", required = false) String buscar,
			@RequestParam(name = "pagina", defaultValue = "0") int pagina, Model modelo) {

		// Establecemos el número de productos que tendrá cada página.
		int tamanioPagina = 10;

		// Evitamos números de página negativos.
		pagina = Math.max(0, pagina);

		// Creamos el objeto que controla la paginación.
		Pageable pageable = PageRequest.of(pagina, tamanioPagina);

		// Declaramos el resultado paginado.
		Page<Producto> productosPagina;

		// Si hay texto de búsqueda, paginamos los resultados encontrados.
		if (buscar != null && !buscar.trim().isEmpty()) {

			buscar = buscar.trim();

			productosPagina = productoService.buscarProductosPaginados(buscar, pageable);

		} else {

			// Si no hay búsqueda, paginamos todos los productos.
			productosPagina = productoService.listarProductosPaginados(pageable);
		}

		// Enviamos los productos de la página actual al Dashboard.
		modelo.addAttribute("productos", productosPagina.getContent());

		// Información necesaria para construir los controles de paginación.
		modelo.addAttribute("paginaActual", productosPagina.getNumber());
		modelo.addAttribute("totalPaginas", productosPagina.getTotalPages());
		modelo.addAttribute("totalResultados", productosPagina.getTotalElements());
		modelo.addAttribute("tamanioPagina", tamanioPagina);
		modelo.addAttribute("hayPaginaAnterior", productosPagina.hasPrevious());
		modelo.addAttribute("hayPaginaSiguiente", productosPagina.hasNext());

		// Conservamos el contador general de productos.
		modelo.addAttribute("totalProductos", productoService.contarProductos());

		// Conservamos el texto escrito en el buscador.
		modelo.addAttribute("buscar", buscar);

		return "productos/listado";
	}

	// ------------------------------------------------------
	// 2. MOSTRAR FORMULARIO DE NUEVO PRODUCTO
	// ------------------------------------------------------

	/**
	 * Muestra el formulario para registrar un producto.
	 *
	 * URL: /productos/nuevo Vista: productos/formulario.html
	 */
	@GetMapping("/productos/nuevo")
	public String mostrarFormulario(Model modelo) {

		modelo.addAttribute("productoForm", new Producto());

		return "productos/formulario";
	}

	// ------------------------------------------------------
	// 3. GUARDAR PRODUCTO
	// ------------------------------------------------------

	/**
	 * Recibe los datos del formulario y los guarda.
	 *
	 * URL: /productos/guardar
	 */
	@PostMapping("/productos/guardar")
	public String guardarProducto(@ModelAttribute("productoForm") Producto producto, RedirectAttributes atributos) {

		productoService.guardarProducto(producto);

		atributos.addFlashAttribute("mensaje", "Producto Guardado Correctamente.");

		return "redirect:/productos";
	}

	// ------------------------------------------------------
	// 4. MOSTRAR FORMULARIO DE EDICION
	// ------------------------------------------------------

	/**
	 * Busca un producto por su ID y muestra sus datos en el formulario para poder
	 * modificarlos.
	 *
	 * URL: /productos/editar/{id}
	 */
	@GetMapping("/productos/editar/{id}")
	public String editarProducto(@PathVariable Long id, Model modelo, RedirectAttributes atributos) {

		Optional<Producto> producto = productoService.buscarPorId(id);

		if (producto.isPresent()) {

			modelo.addAttribute("productoForm", producto.get());

			return "productos/formulario";
		}

		atributos.addFlashAttribute("error", "El producto solicitado NO Existe.");

		return "redirect:/productos";
	}

	// ------------------------------------------------------
	// 5. ELIMINAR PRODUCTO
	// ------------------------------------------------------

	/**
	 * Elimina un producto utilizando su identificador.
	 *
	 * URL: /productos/eliminar/{id}
	 *
	 * Utilizamos POST para evitar eliminar registros mediante una simple peticion
	 * GET.
	 */
	@PostMapping("/productos/eliminar/{id}")
	public String eliminarProducto(@PathVariable Long id, RedirectAttributes atributos) {

		if (productoService.buscarPorId(id).isPresent()) {

			productoService.eliminarProducto(id);

			atributos.addFlashAttribute("mensaje", "Producto Eliminado Correctamente.");

		} else {

			atributos.addFlashAttribute("error", "NO se ha Encontrado el Producto.");
		}

		return "redirect:/productos";
	}

}
