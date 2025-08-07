package com.jklis.faulty.data.producer.kafka.listener;

import com.jklis.data.service.commons.messages.Event;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EventListener {

    @KafkaListener(topics="EVENT", groupId="new-2", 
            containerFactory = "eventListenerContainerFactory")
    public void receiveEvents(Event event) {
        System.out.println(event);
    }

}
