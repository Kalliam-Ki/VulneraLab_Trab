package br.unipar.frameworks.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductUpdateRequest(
    @Size(max = 100)
    String name,

    @Size(max = 1000)
    String description,

    @Positive
    BigDecimal price
) {}