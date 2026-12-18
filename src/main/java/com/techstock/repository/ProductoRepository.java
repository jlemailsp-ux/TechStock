
package com.techstock.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.techstock.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Busca productos por nombre, categoría, marca o modelo.
    // La búsqueda no distingue entre mayúsculas y minúsculas.
    @Query("""
            SELECT p FROM Producto p
            WHERE LOWER(p.producto) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(p.categoria) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(p.marca) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(p.modelo) LIKE LOWER(CONCAT('%', :texto, '%'))
            """)
    List<Producto> buscarPorTexto(@Param("texto") String texto);
    
    // Busca productos por texto y devuelve los resultados paginados.
    @Query("""
            SELECT p FROM Producto p
            WHERE LOWER(p.producto) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(p.categoria) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(p.marca) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(p.modelo) LIKE LOWER(CONCAT('%', :texto, '%'))
            """)
    
    Page<Producto> buscarPorTextoPaginado(
            @Param("texto") String texto,
            Pageable pageable);
}
