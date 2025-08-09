package com.jklis.faulty.data.consumer.kafka.listener;

import com.jklis.data.service.commons.kafka.messages.Data;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventListener {
    
    @Value("${data.providers.number}")
    private int numberOfProviders;

    @KafkaListener(topics = "DATA", containerFactory = "faultyDataListenerContainerFactory")
    public void receiveData(Data data) throws IOException {
        System.out.println("Data received for file: " + data.getName());
        System.out.println("value: " + data.getValue());
//        List<OneByteBoolContainer> temp = new ArrayList<>(data.getValue().length);
//        for (int i = 0; i < data.getValue().length; i++) {
//            temp.add(new OneByteBoolContainer(data.getValue()[i]));
//        }
//        System.out.println(temp);
    }

}
