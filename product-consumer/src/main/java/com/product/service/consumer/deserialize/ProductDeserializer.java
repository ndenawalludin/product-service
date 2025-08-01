package com.product.service.consumer.deserialize;

import com.product.service.consumer.model.entity.Product;
import io.quarkus.kafka.client.serialization.JsonbDeserializer;

public class ProductDeserializer extends JsonbDeserializer<Product> {
    public ProductDeserializer() {
        super(Product.class);
    }
}
