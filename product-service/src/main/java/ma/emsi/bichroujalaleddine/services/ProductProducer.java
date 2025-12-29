package ma.emsi.bichroujalaleddine.services;

import ma.emsi.bichroujalaleddine.events.ProductEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service
public class ProductProducer {
    private final KafkaTemplate<String, ProductEvent>
            kafkaTemplate;
    public ProductProducer(KafkaTemplate<String, ProductEvent>
                                   kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void send(ProductEvent event) {
        kafkaTemplate.send("emsi-topic", event);
        System.out.println("✅ Sent product event: " +
                event.getProductName());
    }
}