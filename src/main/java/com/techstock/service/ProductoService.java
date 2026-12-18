
package com.techstock.service;

/* 
 * Importaciones necesarias
 * */
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.techstock.model.Producto;
import com.techstock.repository.ProductoRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * ========================================================== CLASE:
 * ProductoService PROYECTO: TechStock
 * 
 * 1. El Controller recibirá los datos del formulario. 2. El Service gestionará
 * la operación. 3. El Repository guardará el producto en MySQL.
 *
 * DESCRIPCION: Esta clase contiene la logica de negocio relacionada con la
 * gestion de los productos del inventario.
 *
 * Actua como intermediaria entre el Controller y el Repository.
 * ==========================================================
 */

@Service
public class ProductoService {

	// Repository encargado de acceder a MySQL
	private final ProductoRepository productoRepository;

	/**
	 * Constructor. No creamos manualmente el Repository con new. Spring se encarga
	 * de proporcionarnos automáticamente una instancia cuando construye el Service.
	 * Esto se conoce como inyección de dependencias por constructor.
	 */
	public ProductoService(ProductoRepository productoRepository) {
		this.productoRepository = productoRepository;
	}

	// ------------------------------------------------------
	// 1. LISTAR TODOS LOS PRODUCTOS
	// ------------------------------------------------------

	/**
	 * Recupera todos los productos de la base de datos.
	 */
	public List<Producto> listarProductos() {

		return productoRepository.findAll();
	}

	// ------------------------------------------------------
	// 2. BUSCAR PRODUCTO POR ID
	// ------------------------------------------------------

	/**
	 * Busca un producto utilizando su identificador.
	 */
	public Optional<Producto> buscarPorId(Long id) {

		return productoRepository.findById(id);
	}

	// ------------------------------------------------------
	// 3. GUARDAR PRODUCTO
	// ------------------------------------------------------

	/**
	 * Guarda un producto nuevo o actualiza uno existente.
	 */
	public Producto guardarProducto(Producto producto) {

		return productoRepository.save(producto);
	}

	// ------------------------------------------------------
	// 4. ELIMINAR PRODUCTO
	// ------------------------------------------------------

	/**
	 * Elimina un producto utilizando su identificador.
	 */
	public void eliminarProducto(Long id) {

		productoRepository.deleteById(id);
	}

	// ------------------------------------------------------
	// 5. CONTAR PRODUCTOS
	// ------------------------------------------------------

	/**
	 * Devuelve el numero total de productos registrados. Este metodo nos servira
	 * para las tarjetas del Dashboard.
	 */
	public long contarProductos() {

		return productoRepository.count();
	}
	
	/**
	 * Busca productos por nombre, categoría, marca o modelo.
	 */
	public List<Producto> buscarProductos(String texto) {
	    return productoRepository.buscarPorTexto(texto);
	}
	
	// Devuelve todos los productos organizados por páginas.
	public Page<Producto> listarProductosPaginados(Pageable pageable) {
	    return productoRepository.findAll(pageable);
	}

	// Busca productos y devuelve los resultados organizados por páginas.
	public Page<Producto> buscarProductosPaginados(String texto, Pageable pageable) {
	    return productoRepository.buscarPorTextoPaginado(texto, pageable);
	}
}
