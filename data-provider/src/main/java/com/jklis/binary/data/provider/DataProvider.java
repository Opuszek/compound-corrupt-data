package com.jklis.binary.data.provider;

import com.jklis.binary.data.library.utils.Utilities;
import com.jklis.binary.data.provider.services.DataService;
import com.jklis.data.service.commons.configuration.KafkaEventConfiguration;
import com.jklis.data.service.commons.kafka.messages.Event;
import com.jklis.data.service.commons.kafka.messages.Topic;
import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Import;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
@Import(KafkaEventConfiguration.class)
public class DataProvider {

    private static Logger LOGGER = Logger.getLogger(DataProvider.class.getName());

    @Autowired
    private KafkaTemplate<String, Event> kafkaTemplate;

    @Autowired
    DataService dataService;

    @Value("${data.number_of_files}")
    private int FIL_NUM_PARAM;
    @Value("${data.filename.length:10}")
    private int FILENAME_LENGTH;

    public static void main(String[] args) throws IOException {
        SpringApplication.run(DataProvider.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void createData() {
        Map<String, Boolean> createdFiles = IntStream.range(1, FIL_NUM_PARAM + 1)
                .mapToObj(i -> Utilities.generateRandomFileName(FILENAME_LENGTH))
                .collect(Collectors.toMap(s -> s, dataService::createFileWithRandomData));

        createdFiles.entrySet()
                .stream()
                .filter(e -> e.getValue())
                .forEach(e
                        -> kafkaTemplate.send(
                        Topic.EVENT.name(), new Event(Event.Type.NEW_FILE, e.getKey()))
                );

        logCreatingFiles(createdFiles);
    }
    
    private void logCreatingFiles(Map<String, Boolean> createdFiles) {

        long numberOfSuccesses = createdFiles.entrySet()
                .stream()
                .filter(e -> e.getValue())
                .count();

        long numberOfFailures = createdFiles.entrySet()
                .stream()
                .filter(e -> !e.getValue())
                .count();
        
        LOGGER.log(Level.INFO, String.format("%d files have been created", numberOfSuccesses));

        LOGGER.log(numberOfFailures > 0 ? Level.WARNING : Level.INFO,
                String.format("Creation of %d files failed", numberOfFailures));

    }

}
