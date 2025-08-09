package com.jklis.faulty.data.consumer.kafka.listener;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.containers.TwoByteValueContainer;
import com.jklis.data.service.commons.kafka.messages.AnalyzedData;
import com.jklis.data.service.commons.kafka.messages.Event;
import static com.jklis.data.service.commons.kafka.messages.Event.Type.EXCEPTION;
import com.jklis.data.service.commons.kafka.messages.FaultyData;
import com.jklis.data.service.commons.kafka.messages.Topic;
import com.jklis.faulty.data.consumer.service.FaultyDataService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EventListener {

    @Value("${data.providers.number}")
    private int numberOfProviders;

    @Autowired
    private FaultyDataService service;

    @Autowired
    private KafkaTemplate<String, AnalyzedData> dataTemplate;

    @Autowired
    private KafkaTemplate<String, Event> eventTemplate;

    private final Map<String, List<List<OneByteBoolContainer>>> fileToFaultyData = new HashMap<>();

    @KafkaListener(topics = "FAULTY_DATA", containerFactory = "faultyDataListenerContainerFactory")
    public void receiveData(FaultyData message) throws IOException {

        String filename = message.getName();

        List<OneByteBoolContainer> data = IntStream
                .range(0, message.getValue().length)
                .mapToObj(i -> new OneByteBoolContainer(message.getValue()[i]))
                .collect(Collectors.toList());

        fileToFaultyData.computeIfAbsent(filename, v -> new ArrayList<List<OneByteBoolContainer>>())
                .add(data);

        if (fileToFaultyData.get(filename).size() >= numberOfProviders) {
            analyzeAndSendResults(filename);
            fileToFaultyData.remove(filename);
        }

    }

    private void analyzeAndSendResults(String filename) {
        List<List<OneByteBoolContainer>> faultyData = fileToFaultyData.get(filename);
        verifyData(filename, faultyData);
        long dataLength = faultyData.stream().map(List::size).findFirst().get();

        List<TwoByteValueContainer> analyzedData = new ArrayList<>((int) dataLength);

        for (int bytePosition = 0; bytePosition < dataLength; bytePosition++) {
            List<OneByteBoolContainer> matchingData = new ArrayList<>(numberOfProviders);
            for (int provider = 0; provider < numberOfProviders; provider++) {
                matchingData.add(faultyData.get(provider).get(bytePosition));
            }

            analyzedData.add(service.compundData(matchingData));
        }

        char[] analyzedBitData = new char[analyzedData.size()];
        IntStream.range(0, analyzedData.size())
                .forEach(i -> analyzedBitData[i] = analyzedData.get(i).bitData());

        dataTemplate.send(Topic.ANALYZED_DATA.name(),
                new AnalyzedData(filename, analyzedBitData));
    }

    private void verifyData(String filename, List<List<OneByteBoolContainer>> data) {
        long uniqueDataLengths = data.stream().map(List::size).distinct().count();

        if (uniqueDataLengths != 1) {

            String exceptionMessage = String.format("Data send for file %s was of unequal length", filename);
            eventTemplate.send(Topic.EVENT.name(),
                    new Event(EXCEPTION, exceptionMessage)
            );
            fileToFaultyData.remove(filename);
            throw new IllegalStateException(exceptionMessage);

        }
    }
}
