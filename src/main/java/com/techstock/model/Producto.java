
package com.techstock.model;

// Importaciones de JPA para relacionar Java con MySQL
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import java.math.BigDecimal;

/**
 * ========================================================== CLASE: Producto
 * PROYECTO: TechStock
 *
 * DESCRIPCION: Esta clase representa un producto del inventario. Cada objeto
 * Producto se correspondera con un registro de la tabla "productos" de nuestra
 * base de datos MySQL.
 *
 * TECNOLOGIA: Spring Boot + Spring Data JPA
 * ==========================================================
 */

@Entity
@Table(name = "productos")
public class Producto {

	// ------------------------------------------------------
	// 1. ATRIBUTOS DE LA ENTIDAD
	// ------------------------------------------------------

	/**
	 * Identificador unico del producto. Se genera automaticamente en la base de
	 * datos.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/**
	 * Nombre o descripcion del producto.
	 */
	@Column(nullable = false, length = 100)
	private String producto;

	/**
	 * Categoria a la que pertenece el producto.
	 */
	@Column(nullable = false, length = 50)
	private String categoria;

	/**
	 * Marca o fabricante del producto.
	 */
	@Column(nullable = false, length = 50)
	private String marca;

	/**
	 * Modelo comercial del producto.
	 */
	@Column(nullable = false, length = 50)
	private String modelo;

	/**
	 * Precio de venta del producto. Utilizamos Double por sencillez inicial.
	 */
	@Column(nullable = false)
	private BigDecimal precio;

	/**
	 * Cantidad de unidades disponibles en almacen.
	 */
	@Column(nullable = false)
	private Integer stock;

	// ------------------------------------------------------
	// 2. CONSTRUCTOR VACIO
	// ------------------------------------------------------

	/**
	 * Constructor sin parametros. JPA necesita este constructor para crear objetos
	 * de esta entidad cuando recupera datos de MySQL.
	 */
	public Producto() {
	}

	// ------------------------------------------------------
	// 3. METODOS GETTERS Y SETTERS
	// ------------------------------------------------------

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public BigDecimal getPrecio() {
		return precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	// ------------------------------------------------------
	// 4. METODO TOSTRING
	// ------------------------------------------------------

	/**
	 * Devuelve una representacion textual del producto. Resulta util para realizar
	 * comprobaciones y depuracion.
	 */
	@Override
	public String toString() {
		return "Producto [id=" + id + ", producto=" + producto + ", categoria=" + categoria + ", marca=" + marca
				+ ", modelo=" + modelo + ", precio=" + precio + ", stock=" + stock + "]";
	}

}
