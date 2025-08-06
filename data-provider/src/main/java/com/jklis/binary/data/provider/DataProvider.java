package com.jklis.binary.data.provider;

import com.jklis.binary.data.library.utils.Utilities;
import com.jklis.binary.data.provider.services.KafkaService;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class DataProvider {

    private static Logger LOGGER = Logger.getLogger(Utilities.class.getName());
    private static final KafkaService service = new KafkaService();

    @Value("${data.number_of_files}")
    private int FIL_NUM_PARAM;
    @Value("${data.bytes_per_file}")
    private int BYTES_PER_FILE;
    @Value("${data.directory}")
    private String DATA_DIR_PARAM;

    public static void main(String[] args) throws IOException {
        SpringApplication.run(DataProvider.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void createData() {
        System.out.println("Number of files: " + FIL_NUM_PARAM);
        System.out.println("bytes: " + BYTES_PER_FILE);
        System.out.println("dir: " + DATA_DIR_PARAM);
        Integer numberOfFiles = FIL_NUM_PARAM;
        Integer bytesPerFile = BYTES_PER_FILE;
        String directory = DATA_DIR_PARAM;
        List<Boolean> successes = IntStream.range(1, numberOfFiles + 1)
                .mapToObj(i -> Utilities.createFileWithRandomData(directory + i, bytesPerFile))
                .collect(Collectors.toList());
        long numberOfFailures = successes.stream().filter(b -> !b).count();
        LOGGER.log(numberOfFailures > 0 ? Level.WARNING : Level.INFO,
                String.format("Creation of %d files failed", numberOfFailures));
    }
}
