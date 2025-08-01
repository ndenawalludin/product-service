package com.product.service.publisher.controller;

import com.product.service.publisher.model.dto.ProductDTO;
import com.product.service.publisher.service.ProductService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductController {

    @Inject
    ProductService productService;

    @POST
    public Response sendProduct(ProductDTO product) {
        return productService.sendProductToKafka(product);
    }
}
