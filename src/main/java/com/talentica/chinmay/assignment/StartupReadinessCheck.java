package com.talentica.chinmay.assignment;

import com.talentica.chinmay.assignment.config.KafkaConfig;
import com.talentica.chinmay.assignment.model.Product;
import com.talentica.chinmay.assignment.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StartupReadinessCheck {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private KafkaTemplate kafkaTemplate;

    @EventListener(ApplicationReadyEvent.class)
    void onReadyTestInfra(){

        List<Product> products = productRepository.findAll();
        for(Product product: products){
            System.out.println(product.getName());
        }

        new Thread(()->{
            kafkaTemplate.send("payment","sending message in kafka");
        }).start();
    }

    @KafkaListener(topics = "${spring.kafka.topics.payment}", groupId = "consumer-group-1")
    public void listenToMessage(String message){
        System.out.println("received message "+message);
    }
}
