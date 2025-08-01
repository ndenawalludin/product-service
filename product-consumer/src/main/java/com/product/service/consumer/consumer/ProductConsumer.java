package com.product.service.consumer.consumer;

import com.product.service.consumer.model.entity.Product;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Outgoing;
import org.jboss.logging.Logger;

import java.time.Instant;

@ApplicationScoped
public class ProductConsumer {

    private static final Logger LOG = Logger.getLogger(ProductConsumer.class);

    @Incoming("products-in")
    @Outgoing("products-out")
    @Transactional
    public Product process(Product productFromKafka) {
        LOG.infof("Menerima produk dari Kafka: %s", productFromKafka.getName());

        productFromKafka.setProcessedTimestamp(Instant.now());
        LOG.info("Data dimanipulasi, menambahkan timestamp.");

        productFromKafka.persist();
        LOG.infof("Produk '%s' berhasil disimpan ke database dengan ID: %d", productFromKafka.getName(), productFromKafka.id);

        return productFromKafka;
    }
}
