package com.product.service.publisher.model.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.Builder;
import lombok.Data;

@RegisterForReflection
@Data
@Builder
public final class ProductDTO {
    private final String name;
    private final double price;
}
