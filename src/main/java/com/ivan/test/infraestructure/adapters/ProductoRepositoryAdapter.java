package com.ivan.test.infraestructure.adapters;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ivan.test.domain.entities.Producto;
import com.ivan.test.domain.repositories.ProductoRepository;
import com.ivan.test.infraestructure.entities.ProductoEntity;
import com.ivan.test.infraestructure.mappers.ProductoMapper;
import com.ivan.test.infraestructure.repositories.ProductoJpaRepository;

@Repository
public class ProductoRepositoryAdapter implements ProductoRepository {

    private final ProductoJpaRepository productoJpaRepository;

    public ProductoRepositoryAdapter(ProductoJpaRepository productoJpaRepository) {
        this.productoJpaRepository = productoJpaRepository;
    }

    @Override
    public List<Producto> findByCodigo(String codigo) {
        return productoJpaRepository.findByCodigo(codigo).stream()
                .map(ProductoMapper::toDomain)
                .toList();
    }

    @Override
    public List<Producto> saveAll(List<Producto> productos) {
        final List<ProductoEntity> entities = productos.stream()
                .map(producto -> ProductoMapper.copy(producto, buscarOCrear(producto.getProductoId())))
                .toList();

        return productoJpaRepository.saveAll(entities).stream()
                .map(ProductoMapper::toDomain)
                .toList();
    }

    private ProductoEntity buscarOCrear(Long productoId) {
        if (null == productoId) {
            return new ProductoEntity();
        }
        return productoJpaRepository.findById(productoId).orElseThrow();
    }
}
