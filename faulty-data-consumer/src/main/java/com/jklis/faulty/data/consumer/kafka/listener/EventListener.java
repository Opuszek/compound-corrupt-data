package com.jklis.faulty.data.consumer.kafka.listener;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import com.jklis.data.service.commons.messages.Data;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventListener {

    @KafkaListener(topics = "DATA", containerFactory = "dataListenerContainerFactory")
    public void receiveData(Data data) throws IOException {
        System.out.println("Data received for file: " + data.getName());
        List<OneByteBoolContainer> temp = new ArrayList<>(data.getValue().length);
        for (int i = 0; i < data.getValue().length; i++) {
            temp.add(new OneByteBoolContainer(data.getValue()[i]));
        }
        System.out.println(temp);
    }

}
