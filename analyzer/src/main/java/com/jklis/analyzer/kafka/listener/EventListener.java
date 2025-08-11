package com.jklis.analyzer.kafka.listener;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.containers.TwoByteValueContainer;
import static com.jklis.data.service.commons.containers.TwoByteValueContainer.Value.UNKNOWN;
import com.jklis.data.service.commons.kafka.messages.AnalyzedData;
import com.jklis.data.service.commons.utilities.Utilities;
import static com.jklis.data.service.commons.utilities.Utilities.readDataFile;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventListener {

    private static Logger LOGGER = Logger.getLogger(EventListener.class.getName());

    @Value("${data.directory}")
    private String DATA_DIRECTORY;

    @Value("${report.directory}")
    private String REPORT_DIRECTORY;

    private final static String REPORT_FILE_NAME = "report.txt";

    private boolean isReportFileCreated = false;

    @KafkaListener(topics = "ANALYZED_DATA", containerFactory = "analyzedDataListenerContainerFactory")
    public void receiveData(AnalyzedData message) throws IOException {
        List<OneByteBoolContainer> data = readDataFile(DATA_DIRECTORY + message.getName());
        List<TwoByteValueContainer> analyzedData = IntStream.range(0, data.size())
                .mapToObj(i -> new TwoByteValueContainer(message.getValue()[i]))
                .collect(Collectors.toList());

        generateReport(message.getName(), data, analyzedData);
    }

    public void generateReport(String filename, List<OneByteBoolContainer> data,
            List<TwoByteValueContainer> analyzedData) throws IOException {

        String fullPath = REPORT_DIRECTORY + REPORT_FILE_NAME;
        if (!isReportFileCreated) {
            createReportFile(fullPath);
        }

        long numberOfUnknownBytes = analyzedData.stream()
                .mapToLong(c -> Utilities.countValues(c, UNKNOWN))
                .reduce(0, Long::sum);

        long numberOfFalsePositives = IntStream.range(0, data.size())
                .mapToLong(i -> Utilities.countFalsePositives(data.get(i), analyzedData.get(i)))
                .reduce(0, Long::sum);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fullPath, true))) {
            String report = String.format("File %s had %d unknownValues and %d false positives%s",
                    filename, numberOfUnknownBytes, numberOfFalsePositives, System.lineSeparator());
            writer.append(report);
        }
    }

    public void createReportFile(String fullPath) throws IOException {
        try {
            Path reportPath = Paths.get(fullPath);
            Files.createFile(reportPath);
        } catch (FileAlreadyExistsException e) {
            LOGGER.log(Level.WARNING, String.format("File %s already exists", fullPath));
        } finally {
            isReportFileCreated = true;
        }
    }

}
