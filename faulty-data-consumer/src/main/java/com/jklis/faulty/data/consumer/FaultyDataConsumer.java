package com.jklis.faulty.data.consumer;

import com.jklis.data.service.commons.configuration.KafkaAnalyzedDataConfiguration;
import com.jklis.data.service.commons.configuration.KafkaEventConfiguration;
import com.jklis.data.service.commons.configuration.KafkaFaultyDataConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
@EnableScheduling
@Import({KafkaEventConfiguration.class, KafkaFaultyDataConfiguration.class, KafkaAnalyzedDataConfiguration.class})
public class FaultyDataConsumer {

    public static void main(String[] args) {
        SpringApplication.run(FaultyDataConsumer.class, args);
    }

    @Scheduled(fixedRate = 1 * 1000 * 60 * 60)
    public void keepApplicationAlive() {
        //It is a way of keeping the spring application running without a webserver
    }
}
