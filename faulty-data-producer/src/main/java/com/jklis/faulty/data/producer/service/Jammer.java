package com.jklis.faulty.data.producer.service;

import com.jklis.data.service.commons.containers.OneByteBoolContainer;
import java.util.Random;
import java.util.stream.IntStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class Jammer {

    @Value("${data.corruption.percent}")
    private int CORRUPTION_PERCENT;
    
    private final static Random random = new Random();

    public void corruptData(OneByteBoolContainer container) {
        if (container == null) {
            return;
        }
        
        IntStream.range(0, container.size())
                .filter(i -> getRandomBoolean(CORRUPTION_PERCENT))
                .forEach(i -> container.set(i, !container.get(i)));
    }

    boolean getRandomBoolean(int percentChance) {
        int randomNumber = random.nextInt(100);
        return percentChance > randomNumber;
    }

}
