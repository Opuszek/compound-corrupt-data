package com.jklis.binary.data.provider.services;

import java.time.Duration;
import java.util.Arrays;
import java.util.Properties;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;

public class KafkaService {
    
    private final Properties properties = new Properties();
    
    public KafkaService() {
        properties.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        properties.put(ConsumerConfig.GROUP_ID_CONFIG, "DataProvider");
        properties.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
    }

    public void readEvent() {
        try (final Consumer<Long, String> consumer = new KafkaConsumer<>(properties)) {
            final String topic = "events";
            consumer.subscribe(Arrays.asList(topic));
            consumer
                    .poll(Duration.ofMinutes(1))
                    .forEach(System.out::println);
        }
    }

}
