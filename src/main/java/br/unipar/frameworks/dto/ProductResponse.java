package br.unipar.frameworks.dto;

import br.unipar.frameworks.model.Product;

import java.math.BigDecimal;

// DTO com apenas os campos públicos do produto

public record ProductResponse(
    Long id,
    String name,
    String description,
    BigDecimal price
) {
    public ProductResponse(Product product) {
        this(product.getId(), product.getName(), product.getDescription(), product.getPrice());
    }
}