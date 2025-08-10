package com.jklis.analyzer.kafka.listener;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.containers.TwoByteValueContainer;
import com.jklis.data.service.commons.kafka.messages.AnalyzedData;
import static com.jklis.data.service.commons.utilities.Utilities.readDataFile;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventListener {

    @Value("${data.directory}")
    private String DATA_DIRECTORY;

    @KafkaListener(topics = "ANALYZED_DATA", containerFactory = "analyzedDataListenerContainerFactory")
    public void receiveData(AnalyzedData message) throws IOException {
        List<OneByteBoolContainer> data = readDataFile(DATA_DIRECTORY + message.getName());
        List<TwoByteValueContainer> analyzedData = IntStream.range(0, data.size())
                .mapToObj(i -> new TwoByteValueContainer(message.getValue()[i]))
                .collect(Collectors.toList());

        
    }

}
