package com.jklis.faulty.data.producer;

import com.jklis.data.service.commons.configuration.KafkaConfiguration;
import java.util.logging.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
@EnableScheduling
@Import(KafkaConfiguration.class)
public class FaultyDataProducer {
    
    private static Logger LOGGER = Logger.getLogger(FaultyDataProducer.class.getName());

    public static void main(String[] args) {
        SpringApplication.run(FaultyDataProducer.class, args);
    }

    @Scheduled(fixedRate = 1 * 1000 * 60 *60)
    public void reportCurrentTime() {
        // it keeps the application alive until explicitly closed
    }
}
