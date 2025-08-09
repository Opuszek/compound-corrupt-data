package com.jklis.faulty.data.producer.kafka.listener;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.kafka.messages.Event;
import com.jklis.data.service.commons.kafka.messages.FaultyData;
import com.jklis.data.service.commons.kafka.messages.Topic;
import com.jklis.faulty.data.producer.service.Jammer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EventListener {

    @Value("${data.directory}")
    private String DATA_DIRECTORY;

    @Autowired
    private KafkaTemplate<String, FaultyData> dataTemplate;

    @KafkaListener(topics = "EVENT", containerFactory = "eventListenerContainerFactory")
    public void receiveEvents(Event event) throws IOException {
        if (event.getType() == Event.Type.NEW_FILE) {
            List<OneByteBoolContainer> data = readDataFile(DATA_DIRECTORY + event.getValue());
            byte[] rawData = new byte[data.size()];
            for (int i = 0; i < data.size(); i++) {
                Jammer.corruptData(data.get(i));
                rawData[i] = data.get(i).bitData();
            }
            dataTemplate.send(Topic.FAULTY_DATA.name(), new FaultyData(event.getValue(), rawData));
        }
    }

    public static List<OneByteBoolContainer> readDataFile(String fullPath) throws IOException {
        byte[] data = Files.readAllBytes(Paths.get(fullPath));
        List<OneByteBoolContainer> result = new ArrayList<>(data.length);
        for (int i = 0; i < data.length; i++) {
            result.add(new OneByteBoolContainer(data[i]));
        }
        return result;
    }

}
