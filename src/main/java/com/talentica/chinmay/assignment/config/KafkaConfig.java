package com.talentica.chinmay.assignment.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "spring.kafka")
public class KafkaConfig {
    public Map<String, String> topics;

    public String getPaymentTopic(){
        return topics.get("payment");
    }

//    @Bean
//    public ProducerFactory<String, String> producerFactory(){
//        return new DefaultKafkaProducerFactory<String, String>(
//                Map.of(
//                        ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, producer,
//                        ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class,
//                        ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class
//                )
//        );
//    }
//
//    @Bean
//    public ConsumerFactory<String, String> consumerFactory(){
//        System.out.println("----------------------");
//        System.out.println(consumer);
//        return new DefaultKafkaConsumerFactory<String, String>(
//                Map.of(
//                        ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, consumer,
//                        ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringSerializer.class,
//                        ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringSerializer.class,
//                        ConsumerConfig.GROUP_ID_CONFIG, consumerGroup
//                )
//        );
//    }
//
//    @Bean
//    public KafkaTemplate<String, String> kafkaTemplate(){
//        return new KafkaTemplate<String, String>(producerFactory());
//    }
//
//    @Bean
//    public ConcurrentKafkaListenerContainerFactory<String, String> listenerContainerFactory(){
//        ConcurrentKafkaListenerContainerFactory<String, String> factory =
//                new ConcurrentKafkaListenerContainerFactory<>();
//        factory.setConsumerFactory(consumerFactory());
//        return factory;
//    }
}
