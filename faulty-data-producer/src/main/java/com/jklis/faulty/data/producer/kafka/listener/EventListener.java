package com.jklis.faulty.data.producer.kafka.listener;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.kafka.messages.Event;
import com.jklis.data.service.commons.kafka.messages.FaultyData;
import com.jklis.data.service.commons.kafka.messages.Topic;
import static com.jklis.data.service.commons.utilities.Utilities.readDataFile;
import com.jklis.faulty.data.producer.service.Jammer;
import java.io.IOException;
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
    Jammer jammer;

    @Autowired
    private KafkaTemplate<String, FaultyData> dataTemplate;

    @KafkaListener(topics = "EVENT", containerFactory = "eventListenerContainerFactory")
    public void receiveEvents(Event event) throws IOException {
        if (event.getType() == Event.Type.NEW_FILE) {
            List<OneByteBoolContainer> data = readDataFile(DATA_DIRECTORY + event.getValue());
            byte[] rawData = new byte[data.size()];
            for (int i = 0; i < data.size(); i++) {
                jammer.corruptData(data.get(i));
                rawData[i] = data.get(i).bitData();
            }
            dataTemplate.send(Topic.FAULTY_DATA.name(), new FaultyData(event.getValue(), rawData));
        }
    }

}
