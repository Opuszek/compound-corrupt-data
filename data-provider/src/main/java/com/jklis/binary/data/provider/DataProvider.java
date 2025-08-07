package com.jklis.binary.data.provider;

import com.jklis.binary.data.library.utils.Utilities;
import com.jklis.binary.data.provider.services.DataService;
import com.jklis.data.service.commons.configuration.KafkaConfiguration;
import com.jklis.data.service.commons.messages.Event;
import java.io.IOException;
import java.util.List;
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
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@SpringBootApplication
@EnableScheduling
@Import(KafkaConfiguration.class)
public class DataProvider {

    private static Logger LOGGER = Logger.getLogger(Utilities.class.getName());

    @Autowired
    private KafkaTemplate<String, Event> kafkaTemplate;

    @Autowired
    DataService dataService;

    @Value("${data.number_of_files}")
    private int FIL_NUM_PARAM;
    @Value("${data.filename.length:10}")
    private static int FILENAME_LENGTH;

    public static void main(String[] args) throws IOException {
        SpringApplication.run(DataProvider.class, args);
    }

    @Scheduled(fixedRate = 1 * 1000 * 60) // 1 minute
    public void reportCurrentTime() {
        LOGGER.info("Keeping alive");
    }

    @EventListener(ApplicationReadyEvent.class)
    public void createData() {
        Integer numberOfFiles = FIL_NUM_PARAM;
        List<Boolean> successes = IntStream.range(1, numberOfFiles + 1)
                .mapToObj(String::valueOf)
                .map(dataService::createFileWithRandomData)
                .collect(Collectors.toList());
        long numberOfFailures = successes.stream().filter(b -> !b).count();
        LOGGER.log(numberOfFailures > 0 ? Level.WARNING : Level.INFO,
                String.format("Creation of %d files failed", numberOfFailures));
        kafkaTemplate.send("events", new Event(Event.Type.NEW_FILE, "test event"));
    }

}
