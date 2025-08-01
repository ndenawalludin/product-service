package com.product.service.publisher.service;

import com.product.service.publisher.model.dto.ProductDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.jboss.logging.Logger;

@ApplicationScoped
public class ProductService {

    private static final Logger LOG = Logger.getLogger(ProductService.class);

    @Inject
    @Channel("products-out-producer")
    Emitter<ProductDTO> productEmitter;

    public Response sendProductToKafka(ProductDTO product) {
        LOG.infof("Menerima request produk: %s", product);

        try {
            productEmitter.send(product);
            LOG.infof("Produk '%s' dikirim ke Kafka (fire-and-forget).", product.getName());
            return Response.accepted().build();
        } catch (Exception e) {
            LOG.errorf(e, "Gagal mengirim produk '%s' ke Kafka", product.getName());
            return Response.serverError()
                    .entity("Gagal publish Kafka: " + e.getMessage())
                    .build();
        }
    }
}
